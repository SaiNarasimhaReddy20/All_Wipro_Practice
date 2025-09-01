
    function updateTimer() {
      document.getElementById("timer").innerText = new Date().toLocaleTimeString();
    }
    setInterval(updateTimer, 1000);
    updateTimer();

    
    function createTodoList() {
      let tasks = [];

      function addTask() {
        let task = document.getElementById("taskInput").value.trim();
        if (task) {
          tasks.push(task);
          document.getElementById("taskInput").value = "";
          alert("Task added!");
        } else {
          alert("Please enter a task!");
        }
      }

      function deleteTask() {
        let task = document.getElementById("taskInput").value.trim();
        let index = tasks.indexOf(task);
        if (index > -1) {
          tasks.splice(index, 1);
          document.getElementById("taskInput").value = "";
          alert("Task removed!");
        } else {
          alert("Task not found!");
        }
      }

      function displayTasks() {
        document.getElementById("taskList").innerHTML = tasks.length ? tasks.join("<br>") : "No tasks available";
      }

      return { addTask, deleteTask, displayTasks };
    }

    
    const todo=createTodoList();
    // Calculator (Arrow Functions)
    const add = (a, b) => a + b;
    const sub = (a, b) => a - b;
    const mul = (a, b) => a * b;

    function calculate() {
      let n1 = parseInt(document.getElementById("num1").value);
      let n2 = parseInt(document.getElementById("num2").value);
      let op = document.getElementById("operation").value;

      let result;
      if (op === "+") result = add(n1, n2);
      else if (op === "-") result = sub(n1, n2);
      else if (op === "*") result = mul(n1, n2);

      document.getElementById("calcResult").innerHTML = result;
    }