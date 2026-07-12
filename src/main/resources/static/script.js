function saveEmployee() {

    let empId = document.getElementById("employeeId").value;
    let empName = document.getElementById("employeeName").value;
    let empSal = document.getElementById("employeeSalary").value;
    let department = document.getElementById("Department").value;
let employee = {
    employeeId: empId,
    employeeName: empName,
    employeeSalary: empSal,
    employeeDept: department
};
console.log("Before fetch");
    fetch("http://localhost:8080/save",  { 
        
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(employee)
    })

    
    
    .then(response => response.json())
    .then(data => {
        document.getElementById("result").innerHTML =
            "Employee Saved Successfully!<br><br>" +
            "ID: " + data.employeeId + "<br>" +
            "Name: " + data.employeeName + "<br>" +
            "Salary: " + data.employeeSalary + "<br>" +
            "Department: " + data.employeeDept;
    })
    .catch(error => {
        console.error(error);
        document.getElementById("result").innerHTML =
            "Error while saving employee.";
    });

}