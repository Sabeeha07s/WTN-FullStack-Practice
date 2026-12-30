import React,{useEffect,useState} from "react";import {StudentList} from "../15-Components-JSX/Lab";
function CourseList(){return <ul><li>Java</li><li>Database Systems</li></ul>}
export function withLogger(Wrapped){return function Logged(props){useEffect(()=>{console.log("Mounted",Wrapped.name);return()=>console.log("Unmounted",Wrapped.name)},[]);return <Wrapped {...props}/>}}
const LoggedStudents=withLogger(StudentList),LoggedCourses=withLogger(CourseList);
function Counter({render}){const [count,set]=useState(0);return render(count,()=>set(c=>c+1))}
export default function Lab(){return <><h2>HOC and render props</h2><LoggedStudents/><LoggedCourses/><Counter render={(count,increment)=><button onClick={increment}>Render prop count: {count}</button>}/><p>Normal component renders UI; HOC wraps an existing component with reusable behavior; render prop delegates UI to a passed function.</p></>}