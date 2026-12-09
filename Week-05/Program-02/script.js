function isPrime(n) {
  if (n < 2) return false;
  for (let i = 2; i <= Math.sqrt(n); i++) if (n % i === 0) return false;
  return true;
}
document.getElementById('form').addEventListener('submit', event => {
  event.preventDefault();
  const raw = document.getElementById('number').value;
  const n = Number(raw);
  document.getElementById('result').textContent = raw === '' || !Number.isInteger(n) || n < 0 || n > 999999999 ? 'Enter a nonnegative integer up to 999999999.' : isPrime(n) ? 'Prime' : 'Not prime';
});
