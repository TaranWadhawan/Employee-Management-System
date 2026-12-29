/* Plain JavaScript: no libraries. Every feature is skipped if its element is absent. */
(function () {
    'use strict';
    var $ = function (id) { return document.getElementById(id); };
    var all = function (sel) { return Array.prototype.slice.call(document.querySelectorAll(sel)); };
    var ctx = document.body.getAttribute('data-ctx') || '';

    /* ---------- theme ---------- */
    var root = document.documentElement;
    function setTheme(t) { root.setAttribute('data-theme', t); }
    var saved = null;
    try { saved = localStorage.getItem('theme'); } catch (e) { /* storage blocked */ }
    setTheme(saved || (window.matchMedia('(prefers-color-scheme: dark)').matches ? 'dark' : 'light'));
    all('[data-theme-toggle]').forEach(function (b) {
        b.addEventListener('click', function () {
            var next = root.getAttribute('data-theme') === 'dark' ? 'light' : 'dark';
            setTheme(next);
            try { localStorage.setItem('theme', next); } catch (e) { /* ignore */ }
        });
    });

    /* ---------- show / hide password ---------- */
    all('[data-reveal]').forEach(function (b) {
        b.addEventListener('click', function () {
            var input = $(b.getAttribute('data-reveal'));
            var hidden = input.type === 'password';
            input.type = hidden ? 'text' : 'password';
            b.textContent = hidden ? 'Hide' : 'Show';
        });
    });

    if ($('loginForm')) {
        $('password').addEventListener('keyup', function (e) {
            if (e.getModifierState) { $('capsHint').hidden = !e.getModifierState('CapsLock'); }
        });
    }

    /* ---------- registration ---------- */
    var form = $('registerForm');
    if (form) { setupRegistration(); }

    function setupRegistration() {
        var takenIds = {};   // cache: login id -> true when taken
        var timer;

        function yearsAgo(n) {
            var d = new Date();
            d.setFullYear(d.getFullYear() - n);
            return d.getFullYear() + '-' + ('0' + (d.getMonth() + 1)).slice(-2) + '-' + ('0' + d.getDate()).slice(-2);
        }
        $('dateOfBirth').max = yearsAgo(18);
        $('dateOfBirth').min = yearsAgo(100);

        function loginId() { return $('loginId').value.trim().toLowerCase(); }
        function gender() { return form.querySelector('input[name="gender"]:checked'); }

        /* field name -> function returning an error message, or '' when fine */
        var rules = {
            name: function (v) { return /^.{2,60}$/.test(v.trim()) && !/[0-9]/.test(v) ? '' : 'Enter your name using 2 to 60 letters.'; },
            dateOfBirth: function (v) { return v && v >= $('dateOfBirth').min && v <= $('dateOfBirth').max ? '' : 'Age must be between 18 and 100.'; },
            gender: function () { return gender() ? '' : 'Choose a gender.'; },
            address: function (v) { return v.trim().length >= 5 ? '' : 'Address must be at least 5 characters.'; },
            state: function (v) { return v ? '' : 'Choose a state.'; },
            city: function (v) { return v ? '' : 'Choose a city.'; },
            loginId: function () {
                if (!/^[a-z][a-z0-9_.]{3,29}$/.test(loginId())) {
                    return '4 to 30 characters: start with a letter, then letters, digits, . or _';
                }
                return takenIds[loginId()] ? 'That login id is already taken.' : '';
            },
            password: function (v) { return v.length >= 8 && /[A-Za-z]/.test(v) && /\d/.test(v) ? '' : 'Use 8 or more characters with a letter and a number.'; },
            confirmPassword: function (v) { return v && v === $('password').value ? '' : 'Passwords do not match.'; }
        };
        var names = Object.keys(rules);

        function control(name) { return name === 'gender' ? form.querySelector('input[name="gender"]') : $(name); }

        function check(name) {
            var el = control(name);
            var box = el.closest('.field');
            var message = rules[name](el.value);
            var span = box.querySelector('.error');
            if (!span) {
                span = document.createElement('span');
                span.className = 'error';
                box.appendChild(span);
            }
            span.textContent = message;
            box.classList.toggle('invalid', !!message);
            box.classList.toggle('valid', !message);
            return !message;
        }

        function progress() {
            var done = names.filter(function (n) { return !rules[n](control(n).value); }).length;
            $('progressBar').style.width = (done * 100 / names.length) + '%';
            $('progressText').textContent = done + ' of ' + names.length + ' fields complete';
        }

        function age() {
            var v = $('dateOfBirth').value;
            if (!v) { $('ageHint').textContent = ''; return; }
            var d = new Date(v), now = new Date();
            var a = now.getFullYear() - d.getFullYear();
            if (now.getMonth() < d.getMonth() || (now.getMonth() === d.getMonth() && now.getDate() < d.getDate())) { a--; }
            $('ageHint').textContent = a >= 0 && a < 130 ? '(' + a + ' years)' : '';
        }

        function strength() {
            var v = $('password').value, level = 0;
            if (v.length >= 8) { level++; }
            if (/[A-Za-z]/.test(v) && /\d/.test(v)) { level++; }
            if (/[a-z]/.test(v) && /[A-Z]/.test(v)) { level++; }
            if (/[^A-Za-z0-9]/.test(v) || v.length >= 14) { level++; }
            $('meter').setAttribute('data-level', v ? Math.max(level, 1) : 0);
            $('strengthText').textContent = v ? ['Weak', 'Weak', 'Fair', 'Good', 'Strong'][level]
                                             : '8+ characters, with a letter and a number';
        }

        function count() { $('addressCount').textContent = '(' + $('address').value.length + '/200)'; }

        function checkAvailability() {
            var id = loginId(), hint = $('loginHint');
            clearTimeout(timer);
            hint.textContent = '';
            hint.className = 'hint';
            if (!/^[a-z][a-z0-9_.]{3,29}$/.test(id)) { return; }
            timer = setTimeout(function () {                      // wait until typing pauses
                fetch(ctx + '/api/login-available?loginId=' + encodeURIComponent(id))
                    .then(function (r) { return r.json(); })
                    .then(function (data) {
                        takenIds[id] = !data.available;
                        if (id !== loginId()) { return; }         // stale answer
                        hint.textContent = data.available ? '\u2713 available' : '\u2717 taken';
                        hint.className = 'hint ' + (data.available ? 'good' : 'warn');
                        check('loginId');
                        progress();
                    })
                    .catch(function () { /* the server checks again on submit */ });
            }, 350);
        }

        function loadCities() {
            var city = $('city');
            city.length = 1;
            if (!$('state').value) { return; }
            var state = $('state').value;
            fetch(ctx + '/api/cities?state=' + encodeURIComponent(state))
                .then(function (r) { return r.json(); })
                .then(function (list) {
                    if (state !== $('state').value) { return; }
                    city.length = 1;
                    list.forEach(function (c) { city.add(new Option(c, c)); });
                    progress();
                });
        }

        form.addEventListener('input', function (e) {
            var n = e.target.name;
            if (n === 'loginId') { checkAvailability(); }
            if (n === 'password') { strength(); }
            if (n === 'address') { count(); }
            if (rules[n] && e.target.closest('.field').classList.contains('invalid')) { check(n); }
            progress();
        });
        form.addEventListener('change', function (e) {
            var n = e.target.name;
            if (n === 'state') { loadCities(); }
            if (n === 'dateOfBirth') { age(); }
            if (rules[n]) { check(n); }
            progress();
        });
        form.addEventListener('submit', function (e) {
            var bad = names.filter(function (n) { return !check(n); });
            if (bad.length) {
                e.preventDefault();
                control(bad[0]).focus();
            }
        });

        age(); count(); progress();
    }

    /* ---------- welcome page search ---------- */
    if ($('cardSearch')) {
        $('cardSearch').addEventListener('input', function () {
            var q = this.value.trim().toLowerCase(), shown = 0;
            all('#userGrid .person').forEach(function (card) {
                var match = card.textContent.toLowerCase().indexOf(q) !== -1;
                card.hidden = !match;
                if (match) { shown++; }
            });
            $('noCards').hidden = shown > 0;
        });
    }

    /* ---------- database table: filter, sort, paginate, export ---------- */
    if ($('userTable')) { setupTable(); }

    function setupTable() {
        var body = $('userTable').tBodies[0];
        var heads = all('#userTable th');
        // Each row is parsed once into an object; filtering and sorting work on this array.
        var rows = Array.prototype.map.call(body.rows, function (tr) {
            var cells = Array.prototype.map.call(tr.cells, function (td) { return td.textContent.trim(); });
            return { tr: tr, cells: cells, text: cells.join(' ').toLowerCase() };
        });
        var state = { page: 0, sort: 0, dir: 1 };
        var view = rows;

        function render() {
            var q = $('tableSearch').value.trim().toLowerCase();
            var g = $('genderFilter').value, s = $('stateFilter').value;
            view = rows.filter(function (r) {
                return r.text.indexOf(q) !== -1 && (!g || r.cells[4] === g) && (!s || r.cells[7] === s);
            });
            var numeric = heads[state.sort].getAttribute('data-type') === 'number';
            view.sort(function (a, b) {
                var x = a.cells[state.sort], y = b.cells[state.sort];
                return state.dir * (numeric ? x - y : x.localeCompare(y));
            });
            var size = +$('pageSize').value;
            var pages = Math.max(1, Math.ceil(view.length / size));
            state.page = Math.min(state.page, pages - 1);

            body.textContent = '';
            view.slice(state.page * size, (state.page + 1) * size).forEach(function (r) { body.appendChild(r.tr); });
            $('noRows').hidden = view.length > 0;
            $('pageInfo').textContent = view.length + ' of ' + rows.length + ' rows, page ' + (state.page + 1) + ' of ' + pages;
            $('prevPage').disabled = state.page === 0;
            $('nextPage').disabled = state.page >= pages - 1;
            heads.forEach(function (th, i) {
                th.setAttribute('aria-sort', i !== state.sort ? 'none' : state.dir === 1 ? 'ascending' : 'descending');
            });
        }

        heads.forEach(function (th, i) {
            th.tabIndex = 0;
            function sort() {
                state.dir = state.sort === i ? -state.dir : 1;
                state.sort = i;
                render();
            }
            th.addEventListener('click', sort);
            th.addEventListener('keydown', function (e) { if (e.key === 'Enter') { sort(); } });
        });
        ['tableSearch', 'genderFilter', 'stateFilter', 'pageSize'].forEach(function (id) {
            $(id).addEventListener('input', function () { state.page = 0; render(); });
        });
        $('prevPage').addEventListener('click', function () { state.page--; render(); });
        $('nextPage').addEventListener('click', function () { state.page++; render(); });

        $('exportCsv').addEventListener('click', function () {
            function quote(v) {
                if (/^[=+\-@]/.test(v)) { v = "'" + v; }          // stop spreadsheet formulas
                return '"' + v.replace(/"/g, '""') + '"';
            }
            var lines = [heads.map(function (th) { return quote(th.textContent); }).join(',')];
            view.forEach(function (r) { lines.push(r.cells.map(quote).join(',')); });
            var link = document.createElement('a');
            link.href = URL.createObjectURL(new Blob(['\ufeff' + lines.join('\r\n')], { type: 'text/csv' }));
            link.download = 'employees.csv';
            link.click();
        });
        render();
    }
})();
