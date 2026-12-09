function isArmstrong(n) {
  if (n < 0) return false;
  const digits = String(n).split('');
  return digits.reduce((sum, d) => sum + Number(d) ** digits.length, 0) === n;
}
document.getElementById('form').addEventListener('submit', event => {
  event.preventDefault();
  const raw = document.getElementById('number').value;
  const n = Number(raw);
  document.getElementById('result').textContent = raw === '' || !Number.isInteger(n) || n < 0 || n > 999999999 ? 'Enter a nonnegative integer up to 999999999.' : isArmstrong(n) ? 'Armstrong' : 'Not Armstrong';
});
