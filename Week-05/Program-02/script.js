// Test divisors only up to the square root; a composite has a factor in that range.
function isPrime(n) {
  if (n < 2) return false;
  for (let divisor = 2; divisor * divisor <= n; divisor++) {
    if (n % divisor === 0) return false;
  }
  return true;
}
const form = document.getElementById('form');
form.addEventListener('submit', event => {
  event.preventDefault();
  const raw = document.getElementById('number').value;
  const n = Number(raw);
  const result = document.getElementById('result');
  const trace = document.getElementById('trace');
  trace.replaceChildren();
  if (!raw || !Number.isInteger(n) || n < 0 || n > 999999999) {
    result.textContent = 'Enter a nonnegative integer up to 999999999.';
    return;
  }
  result.textContent = n + (isPrime(n) ? ' is a prime number.' : ' is not a prime number.');
  const heading = document.createElement('h2'); heading.textContent = 'Working steps'; trace.append(heading);
  const list = document.createElement('ol'); trace.append(list);
  function step(text) { const li = document.createElement('li'); li.textContent = text; list.append(li); }
  if (n < 2) { step('Prime numbers must be at least 2.'); return; }
  step('Check divisors from 2 to ' + Math.floor(Math.sqrt(n)) + '.');
  let checks = 0;
  for (let d = 2; d * d <= n; d++) {
    checks++;
    if (checks <= 12 || n % d === 0) step(n + ' % ' + d + ' = ' + n % d);
    if (n % d === 0) break;
  }
  step('Divisors tested: ' + checks + (checks > 12 ? ' (first 12 and any exact divisor shown)' : ''));
});
