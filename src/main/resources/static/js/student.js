const token = localStorage.getItem("token");

function loadStudents() {
    fetch("http://localhost:8080/students", {
        headers: { "Authorization": "Bearer " + token }
    })
    .then(res => res.json())
    .then(data => {
        let list = document.getElementById("list");
        list.innerHTML = "";
        data.forEach(s => {
            let li = document.createElement("li");
            li.innerText = s.name + " - " + s.email;
            list.appendChild(li);
        });
    });
}

function addStudent() {
    fetch("http://localhost:8080/students", {
        method: "POST",
        headers: {
            "Content-Type": "application/json",
            "Authorization": "Bearer " + token
        },
        body: JSON.stringify({
            name: document.getElementById("name").value,
            email: document.getElementById("email").value,
            course: document.getElementById("course").value
        })
    }).then(() => loadStudents());
}

loadStudents();