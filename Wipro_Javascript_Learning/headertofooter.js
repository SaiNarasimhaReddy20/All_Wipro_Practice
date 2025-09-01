document.getElementById("orderform").addEventListener("submit",function(event){

event.preventDefault();

const subjectmarks = {
  Aptitude:100,
  Cultural:75,
  Logical:50,
  Verbal:25,
}

let subjectInput=document.getElementById("subjectInput").value;
let subjectArray=subjectInput.split(",");
let enrolledSubjects=[];

for (let i = 0 ; i < subjectArray.length ; i++){
  enrolledSubjects.push(subjectArray[i].trim());
}
isInList=false;
let totalMarks=0;
for (let i = 0; i < enrolledSubjects.length; i++){
  let subject = enrolledSubjects[i];
  if (subjectmarks[subject]){
    isInList=true;
    totalMarks+=subjectmarks[subject];
  }else{
    console.log("The Subject That You Entered Is Not In The List!")
    let isInList=false;
    break;
  }
}

let isDistinction=false;
if (totalMarks > 100){
  isDistinction=true;
  console.log("Student Passed With Distinction");
}

if (isInList){
const studentReport={
  Subjects : enrolledSubjects,
  Marks_Scored_In_Enrolled_subjects: totalMarks,
  Passed_With_Distinction : isDistinction,
}
console.log(JSON.stringify(studentReport,null,1));
}



});