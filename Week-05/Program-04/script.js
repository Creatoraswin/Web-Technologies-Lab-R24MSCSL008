function linearSearch(items, target) {
  for (let i = 0; i < items.length; i++) if (items[i] === target) return i;
  return -1;
}
document.getElementById('form').addEventListener('submit', event => {
  event.preventDefault();
  const parts = document.getElementById('items').value.split(',').map(s => s.trim());
  const target = Number(document.getElementById('target').value);
  const result = document.getElementById('result');
  if (!parts.every(s => /^-?\d+$/.test(s) && Number.isSafeInteger(Number(s))) || !Number.isSafeInteger(target)) { result.textContent = 'Enter valid integers.'; return; }
  const index = linearSearch(parts.map(Number), target);
  result.textContent = index < 0 ? 'Not found' : `Found at index ${index} (position ${index + 1})`;
});
