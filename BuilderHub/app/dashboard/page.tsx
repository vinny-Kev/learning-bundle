// Kevin Roy Maglaqui
"use client";
import Link from "next/link";
import { useState } from "react";

export default function Home() {
    // State to toggle between grid and list view
    const [isGridView, setIsGridView] = useState(true);

    // Example user projects (replace this with dynamic data later)
    const userProjects = [
        { id: 1, name: "Project 1", details: "Details about project 1", image: "/project1.png" },
        { id: 2, name: "Project 2", details: "Details about project 2", image: "/project2.png" },
        { id: 3, name: "Project 3", details: "Details about project 3", image: "/project3.png" },
    ];

    // Function to toggle the display mode
    const toggleDisplay = () => {
        setIsGridView(!isGridView);
    };

    return (
        // Parent DIV
        <div className="min-h-screen flex flex-col bg-gray-100"> 
            <header className="bg-gray-600 text-white p-4">
                <h1 className="text-xl font-bold">Dashboard</h1>
            </header>
            {/* main */}
            <main className="flex-grow p-8 text-left">
                <h1 className="font-bold text-2xl">Welcome</h1>
                <p>This is your dashboard where you can manage your projects and goals.</p>
                {/* Toggle display button */}
                <button
                    onClick={toggleDisplay}
                    className="mt-4 bg-blue-500 text-white px-4 py-2 rounded ml-auto block"
                >
                    {isGridView ? "☰" : "⊞"}
                </button>

                {/* Projects Section */}
                <div className="mt-4">
                    <h2 className="font-semibold text-xl">Your Projects</h2>
                    <p>Here you can see your recent projects and their status.</p>
                </div>
                
                {/* Floating Add Project Button */}
                <Link href="/add-project">
                    <div className="fixed bottom-28 right-8 flex items-center group">
                        {/* Button */}
                        <div className="bg-green-500 text-white w-12 h-12 flex items-center justify-center rounded-full shadow-lg transition-all duration-300 group-hover:w-auto group-hover:rounded-lg group-hover:px-4">
                            <span className="whitespace-nowrap opacity-0 group-hover:opacity-100 transition-opacity duration-300 ml-2 rounded-full">
                                Add Project
                            </span>
                        </div>
                    </div>
                </Link>
            

                {/* Projects Display */}
                <div
                    className={`mt-4 ${
                        isGridView
                            ? "grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-3 gap-4"
                            : "flex flex-col gap-4"
                    }`}
                >
                    {userProjects.map((project) => (
                        <div key={project.id} className="bg-white p-4 shadow rounded">
                            <h2 className="font-semibold">{project.name}</h2>
                            <p>{project.details}</p>
                            <img
                                src={project.image}
                                alt={project.name}
                                className="mt-2 w-full h-32 object-cover rounded"
                            />
                        </div>
                    ))}
                </div>
            </main>
            <footer className="bg-gray-200 text-center p-4">
                <p>Footer content</p>
                <br />
                <p>SkillPrinter | Kevin Maglaqui | Copyrights</p>
            </footer>
        </div>
    );
}