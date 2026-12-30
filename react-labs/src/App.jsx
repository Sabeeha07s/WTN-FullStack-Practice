import React from "react";import {BrowserRouter,Routes,Route,NavLink,Navigate} from "react-router-dom";
import Lab0 from "./14-React-Setup/Lab.jsx";
import Lab1 from "./15-Components-JSX/Lab.jsx";
import Lab2 from "./16-Props-State/Lab.jsx";
import Lab3 from "./17-Events-Refs-Lifecycle/Lab.jsx";
import Lab4 from "./18-Forms/Lab.jsx";
import Lab5 from "./19-HOC-Render-Props/Lab.jsx";
import Lab6 from "./20-Context-Router/Lab.jsx";
import Lab7 from "./21-Routing-Node/Lab.jsx";
import Lab8 from "./22-React-Mini-Project/Lab.jsx";
const names=["14-React-Setup", "15-Components-JSX", "16-Props-State", "17-Events-Refs-Lifecycle", "18-Forms", "19-HOC-Render-Props", "20-Context-Router", "21-Routing-Node", "22-React-Mini-Project"];
const components=[Lab0,Lab1,Lab2,Lab3,Lab4,Lab5,Lab6,Lab7,Lab8];
export default function App(){return <BrowserRouter><div className="shell"><aside><h2>React labs</h2>{names.map(n=><NavLink key={n} to={"/"+n}>{n.replaceAll("-"," ")}</NavLink>)}</aside><main><Routes><Route path="/" element={<Navigate to={"/"+names[0]} replace/>}/>{names.map((n,i)=>{const Component=components[i];return <Route key={n} path={"/"+n+"/*"} element={<Component/>}/>})}</Routes></main></div></BrowserRouter>}