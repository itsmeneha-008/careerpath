package com.example.careerpath.data

/**
         * Static data containing the roadmaps for all engineering branches.
         * Colors are represented as Hex Longs (e.g., 0xFF + HexCode).
         */
val ROADMAP_DATA = listOf(
        // --- COMPUTER SCIENCE (CSE) ---
        BranchRoadmap(
            id = Branch.CSE,
            name = "Computer Science",
            icon = "Laptop",
            color = 0xFF2563EB, // blue-600
            roadmaps = listOf(
                RoadmapItem(
                    year = Year.FIRST,
                    skills = listOf(
                        Skill("C Programming", listOf(Channel("Neso Academy", "https://youtube.com/c/nesoacademy"), Channel("MyCodeSchool", "https://youtube.com/user/mycodeschool"))),
                        Skill("Web Basics (HTML/CSS)", listOf(Channel("Traversy Media", "https://youtube.com/c/TraversyMedia"), Channel("SuperSimpleDev", "https://youtube.com/c/SuperSimpleDev"))),
                        Skill("Git & GitHub", listOf(Channel("The Net Ninja", "https://youtube.com/c/TheNetNinja"), Channel("Kunwar Kushwaha", "https://youtube.com/c/KunalKushwaha")))
                    )
                ),
                RoadmapItem(
                    year = Year.SECOND,
                    skills = listOf(
                        Skill("Data Structures", listOf(Channel("Abdul Bari", "https://youtube.com/c/AbdulBari6"), Channel("FreeCodeCamp", "https://youtube.com/c/FreeCodeCamp"))),
                        Skill("Java/C++ OOPs", listOf(Channel("Telusko", "https://youtube.com/c/Telusko"), Channel("CodeWithHarry", "https://youtube.com/c/CodeWithHarry"))),
                        Skill("Database (SQL)", listOf(Channel("Programming with Mosh", "https://youtube.com/c/programmingwithmosh"), Channel("HackerRank", "https://hackerrank.com")))
                    )
                ),
                RoadmapItem(
                    year = Year.THIRD,
                    skills = listOf(
                        Skill("Operating Systems", listOf(Channel("Gate Smashers", "https://youtube.com/c/GateSmashers"), Channel("Knowledge Gate", "https://youtube.com/c/KnowledgeGate"))),
                        Skill("Computer Networks", listOf(Channel("Neso Academy", "https://youtube.com/c/nesoacademy"), Channel("Cisco Networking Academy", "https://netacad.com"))),
                        Skill("React/Node.js", listOf(Channel("Web Dev Simplified", "https://youtube.com/c/WebDevSimplified"), Channel("JavaScript Mastery", "https://youtube.com/c/JavaScriptMastery")))
                    )
                ),
                RoadmapItem(
                    year = Year.FOURTH,
                    skills = listOf(
                        Skill("System Design", listOf(Channel("Gaurav Sen", "https://youtube.com/c/GauravSen"), Channel("Concept & Coding", "https://youtube.com/c/ConceptCoding"))),
                        Skill("Cloud (AWS/Azure)", listOf(Channel("AWS Training", "https://aws.amazon.com/training"), Channel("ExamPro", "https://youtube.com/c/ExamProChannel"))),
                        Skill("Interview Prep", listOf(Channel("LeetCode", "https://leetcode.com"), Channel("Striver (takeUforward)", "https://youtube.com/c/takeUforward")))
                    )
                )
            )
        ),

        // --- ELECTRONICS (ECE) ---
        BranchRoadmap(
            id = Branch.ECE,
            name = "Electronics",
            icon = "Cpu",
            color = 0xFF7C3AED, // violet-600
            roadmaps = listOf(
                RoadmapItem(
                    year = Year.FIRST,
                    skills = listOf(
                        Skill("Basic Electronics", listOf(Channel("Great Scott!", "https://youtube.com/c/greatscottlab"), Channel("Engineering Mindset", "https://youtube.com/c/TheEngineeringMindset"))),
                        Skill("Circuit Analysis", listOf(Channel("Neso Academy", "https://youtube.com/c/nesoacademy"), Channel("Michel van Biezen", "https://youtube.com/user/MichelvanBiezen")))
                    )
                ),
                RoadmapItem(
                    year = Year.SECOND,
                    skills = listOf(
                        Skill("Digital Electronics", listOf(Channel("Neso Academy", "https://youtube.com/c/nesoacademy"), Channel("All About Electronics", "https://youtube.com/c/AllAboutElectronics"))),
                        Skill("Microprocessors", listOf(Channel("Bharat Acharya", "https://youtube.com/c/BharatAcharyaEducation"), Channel("Gate Smashers", "https://youtube.com/c/GateSmashers")))
                    )
                ),
                RoadmapItem(
                    year = Year.THIRD,
                    skills = listOf(
                        Skill("VLSI Design", listOf(Channel("VLSI System Design", "https://vlsisystemdesign.com"), Channel("NPTEL", "https://nptel.ac.in"))),
                        Skill("Embedded Systems", listOf(Channel("Embedded Kitchen", "https://youtube.com/c/EmbeddedKitchen"), Channel("Fastbit Embedded", "https://youtube.com/c/FastbitEmbeddedBrainAcademy")))
                    )
                ),
                RoadmapItem(
                    year = Year.FOURTH,
                    skills = listOf(
                        Skill("IoT Projects", listOf(Channel("DroneBot Workshop", "https://youtube.com/c/Dronebotworkshop"), Channel("CircuitDigest", "https://circuitdigest.com"))),
                        Skill("Signal Processing", listOf(Channel("Brian Douglas", "https://youtube.com/c/BrianDouglasControl"), Channel("DSPrelated", "https://dsprelated.com")))
                    )
                )
            )
        ),

        // --- MECHANICAL (ME) ---
        BranchRoadmap(
            id = Branch.ME,
            name = "Mechanical",
            icon = "Settings",
            color = 0xFFEA580C, // orange-600
            roadmaps = listOf(
                RoadmapItem(
                    year = Year.FIRST,
                    skills = listOf(
                        Skill("Engineering Drawing", listOf(Channel("Manas Patnaik", "https://youtube.com/c/ManasPatnaik"), Channel("Tikle's Academy", "https://youtube.com/c/TiklesAcademy"))),
                        Skill("AutoCAD Basics", listOf(Channel("SourceCAD", "https://youtube.com/c/SourceCAD"), Channel("CAD CAM Tutorials", "https://youtube.com/c/CADCAMTutorials")))
                    )
                ),
                RoadmapItem(
                    year = Year.SECOND,
                    skills = listOf(
                        Skill("Thermodynamics", listOf(Channel("The Efficient Engineer", "https://youtube.com/c/TheEfficientEngineer"), Channel("Learn Engineering", "https://youtube.com/c/Lesics"))),
                        Skill("Strength of Materials", listOf(Channel("StructureFree", "https://youtube.com/c/StructureFree"), Channel("NPTEL Mechanical", "https://nptel.ac.in")))
                    )
                ),
                RoadmapItem(
                    year = Year.THIRD,
                    skills = listOf(
                        Skill("SolidWorks/CATIA", listOf(Channel("SolidWorks Tutorials", "https://youtube.com/c/SolidWorksTutorials"), Channel("Innova Systems", "https://youtube.com/user/InnovaSystems"))),
                        Skill("Manufacturing Tech", listOf(Channel("Mechanical Hub", "https://youtube.com/c/MechanicalHub"), Channel("Manufacturing Guide", "https://manufacturingguide.com")))
                    )
                ),
                RoadmapItem(
                    year = Year.FOURTH,
                    skills = listOf(
                        Skill("ANSYS/FEA", listOf(Channel("SimCafe", "https://simcafe.org"), Channel("ANSYS Learning", "https://youtube.com/user/ANSYSHowToVideos"))),
                        Skill("Robotics", listOf(Channel("Skyfi Labs", "https://skyfilabs.com"), Channel("RobotShop", "https://robotshop.com")))
                    )
                )
            )
        ),

        // --- ELECTRICAL (EEE) ---
        BranchRoadmap(
            id = Branch.EEE,
            name = "Electrical",
            icon = "Zap",
            color = 0xFFEAB308, // yellow-500
            roadmaps = listOf(
                RoadmapItem(
                    year = Year.FIRST,
                    skills = listOf(
                        Skill("Network Theory", listOf(Channel("Neso Academy", "https://youtube.com/c/nesoacademy"), Channel("Circuit Globe", "https://circuitglobe.com"))),
                        Skill("Electrical Machines", listOf(Channel("Electrical4U", "https://electrical4u.com"), Channel("Learn Engineering", "https://youtube.com/c/Lesics")))
                    )
                ),
                RoadmapItem(
                    year = Year.SECOND,
                    skills = listOf(
                        Skill("Power Systems", listOf(Channel("Gate Smashers", "https://youtube.com/c/GateSmashers"), Channel("Electrical Engineering Portal", "https://electrical-engineering-portal.com"))),
                        Skill("Control Systems", listOf(Channel("Brian Douglas", "https://youtube.com/c/BrianDouglasControl"), Channel("NPTEL", "https://nptel.ac.in")))
                    )
                ),
                RoadmapItem(
                    year = Year.THIRD,
                    skills = listOf(
                        Skill("Power Electronics", listOf(Channel("Engineering Mindset", "https://youtube.com/c/TheEngineeringMindset"), Channel("All About Circuits", "https://allaboutcircuits.com"))),
                        Skill("MATLAB/Simulink", listOf(Channel("MATLAB", "https://youtube.com/user/matlab"), Channel("APMonitor", "https://youtube.com/user/APMonitorCom")))
                    )
                ),
                RoadmapItem(
                    year = Year.FOURTH,
                    skills = listOf(
                        Skill("Renewable Energy", listOf(Channel("Student Energy", "https://youtube.com/user/studentenergy"), Channel("IRENA", "https://irena.org"))),
                        Skill("PLC/SCADA", listOf(Channel("RealPars", "https://youtube.com/c/RealPars"), Channel("PLC Academy", "https://plcacademy.com")))
                    )
                )
            )
        ),

        // --- AI & MACHINE LEARNING (AIML) ---
        BranchRoadmap(
            id = Branch.AIML,
            name = "AI & ML",
            icon = "Brain",
            color = 0xFF059669, // emerald-600
            roadmaps = listOf(
                RoadmapItem(
                    year = Year.FIRST,
                    skills = listOf(
                        Skill("Python for AI", listOf(Channel("Corey Schafer", "https://youtube.com/c/CoreyMSchafer"), Channel("Programming with Mosh", "https://youtube.com/c/programmingwithmosh"))),
                        Skill("Linear Algebra", listOf(Channel("3Blue1Brown", "https://youtube.com/c/3blue1brown"), Channel("Gilbert Strang (MIT)", "https://ocw.mit.edu")))
                    )
                ),
                RoadmapItem(
                    year = Year.SECOND,
                    skills = listOf(
                        Skill("Statistics", listOf(Channel("StatQuest", "https://youtube.com/c/joshstarmer"), Channel("Khan Academy", "https://youtube.com/c/khanacademy"))),
                        Skill("Data Visualization", listOf(Channel("Data School", "https://youtube.com/c/dataschool"), Channel("Sentdex", "https://youtube.com/c/sentdex")))
                    )
                ),
                RoadmapItem(
                    year = Year.THIRD,
                    skills = listOf(
                        Skill("Machine Learning", listOf(Channel("Andrew Ng", "https://coursera.org/specializations/machine-learning-introduction"), Channel("Krish Naik", "https://youtube.com/c/KrishNaik7"))),
                        Skill("Deep Learning", listOf(Channel("DeepLearning.AI", "https://youtube.com/c/Deeplearningai"), Channel("Lex Fridman", "https://youtube.com/c/lexfridman")))
                    )
                ),
                RoadmapItem(
                    year = Year.FOURTH,
                    skills = listOf(
                        Skill("NLP/Computer Vision", listOf(Channel("Hugging Face", "https://youtube.com/c/HuggingFace"), Channel("PyImageSearch", "https://pyimagesearch.com"))),
                        Skill("MLOps", listOf(Channel("DataTalksClub", "https://youtube.com/c/DataTalksClub"), Channel("Made With ML", "https://madewithml.com")))
                    )
                )
            )
        )
    )
