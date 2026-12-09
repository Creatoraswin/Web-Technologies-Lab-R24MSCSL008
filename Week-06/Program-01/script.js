const value = id => document.getElementById(id).value;
document.getElementById('registration').addEventListener('submit', event => {
  event.preventDefault();
  const errors = [];
  if (!/^[A-Za-z]{6,}$/.test(value('first').trim())) errors.push('First name: at least six alphabets only.');
  if (value('password').length < 6) errors.push('Password: at least six characters.');
  if (!/^[A-Za-z0-9_%+\-]+(?:\.[A-Za-z0-9_%+\-]+)*@[A-Za-z0-9](?:[A-Za-z0-9\-]*[A-Za-z0-9])?(?:\.[A-Za-z0-9](?:[A-Za-z0-9\-]*[A-Za-z0-9])?)*\.[A-Za-z]{2,}$/.test(value('email').trim())) errors.push('Email: use name@domain.com.');
  if (!/^\d{10}$/.test(value('mobile'))) errors.push('Mobile: exactly ten digits.');
  if (!value('last').trim()) errors.push('Last name is required.');
  if (!value('address').trim()) errors.push('Address is required.');
  const list = document.getElementById('errors'); list.replaceChildren();
  const trace = document.getElementById('trace'); trace.replaceChildren();
  const summary = document.createElement('p'); summary.textContent = `${6-errors.length} of 6 validation rules passed.`; trace.append(summary);
  errors.forEach(message => { const li = document.createElement('li'); li.textContent = message; list.appendChild(li); });
  document.getElementById('result').textContent = errors.length ? '' : 'Registration validated (demo only).';
});
