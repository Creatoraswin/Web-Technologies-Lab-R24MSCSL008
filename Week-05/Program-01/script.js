const result = document.getElementById('result');
let count = 0;
function record(kind, message) {
  result.textContent = message;
  const trace = document.getElementById('trace');
  const row = document.createElement('p');
  row.textContent = `Interaction ${++count} — ${kind}: ${message}`;
  trace.prepend(row);
}
function showAlert() { alert('Welcome to Web Technologies Lab!'); record('Alert', 'Message acknowledged.'); }
function showPrompt() { const name = prompt('Enter your name:'); record('Prompt', name === null ? 'Cancelled' : 'Hello, ' + name); }
function showConfirm() { record('Confirm', confirm('Do you want to continue?') ? 'OK selected' : 'Cancel selected'); }
