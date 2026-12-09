// An Armstrong number equals the sum of each digit raised to the digit count.
function isArmstrong(n) {
  if (n < 0) return false;
  const digits = String(n).split('');
  return digits.reduce((sum, digit) => sum + Number(digit) ** digits.length, 0) === n;
}
document.getElementById('form').addEventListener('submit', event => {
  event.preventDefault();
  const raw = document.getElementById('number').value;
  const n = Number(raw), result = document.getElementById('result'), trace = document.getElementById('trace');
  trace.replaceChildren();
  if (!raw || !Number.isInteger(n) || n < 0 || n > 999999999) {
    result.textContent = 'Enter a nonnegative integer up to 999999999.'; return;
  }
  const digits = String(n).split('').map(Number);
  const powers = digits.map(digit => digit ** digits.length);
  result.textContent = n + (isArmstrong(n) ? ' is an Armstrong number.' : ' is not an Armstrong number.');
  const heading = document.createElement('h2'); heading.textContent = 'Digit-by-digit calculation'; trace.append(heading);
  const list = document.createElement('ol');
  digits.forEach((digit,i) => { const li = document.createElement('li'); li.textContent = `${digit} ^ ${digits.length} = ${powers[i]}`; list.append(li); });
  trace.append(list);
  const sum = document.createElement('p'); sum.textContent = `${powers.join(' + ')} = ${powers.reduce((a,b)=>a+b,0)}`; trace.append(sum);
});
