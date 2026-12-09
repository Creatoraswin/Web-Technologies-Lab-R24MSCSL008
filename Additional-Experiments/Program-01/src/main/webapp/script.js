const role = document.getElementById('role');
function update() {
  const student = role.value === 'student';
  document.getElementById('studentField').hidden = !student;
  document.getElementById('facultyField').hidden = student;
  const roll = document.getElementById('roll'), dept = document.getElementById('department');
  roll.disabled = !student; roll.required = student; dept.disabled = student; dept.required = !student;
}
role.addEventListener('change', update); update();
