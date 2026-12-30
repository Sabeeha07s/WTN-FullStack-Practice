import React from "react";import {students} from "../data";
export function Header(){return <header><h2>Student Directory</h2></header>}
export function Footer(){return <footer>Student Management System</footer>}
export function StudentDetails({student}){return <p>ID {student.studentId} • {student.department} • Marks {student.marks}</p>}
export function StudentCard({student}){return <article><strong>{student.studentName}</strong><StudentDetails student={student}/></article>}
export function StudentList(){return <div className="cards">{students.map(s=><StudentCard key={s.studentId} student={s}/>)}</div>}
export default function Lab(){return <><Header/><StudentList/><Footer/></>}