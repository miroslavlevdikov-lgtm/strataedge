package gbcorp.c16.strataedge.com.data.mock

import gbcorp.c16.strataedge.com.domain.model.TVArticle
import gbcorp.c16.strataedge.com.domain.model.TVCase
import gbcorp.c16.strataedge.com.domain.model.STRGTVService

object TVMockDataProvider {

    val services = listOf(
        STRGTVService(
            id = "srv_1",
            title = "Enterprise Cybersecurity Audit",
            category = "Cybersecurity",
            shortDescription = "Comprehensive analysis of your IT infrastructure vulnerabilities and compliance checks.",
            fullDescription = "Our Enterprise Cybersecurity Audit provides a deep dive into your current security posture. We identify vulnerabilities across network, application, and cloud environments, ensuring your organization is protected against modern threats and compliant with industry standards like ISO 27001.",
            image = "https://unichrone.com/blog/wp-content/uploads/Cyber-Security-Audit.jpg",
            isPopular = true,
            benefits = listOf("Identify hidden vulnerabilities", "Ensure compliance readiness", "Protect sensitive data", "Actionable remediation plan"),
            stages = listOf("Initial Scoping", "Vulnerability Scanning", "Penetration Testing", "Reporting & Strategy formulation"),
            outcomes = listOf("Detailed security report", "Risk mitigation strategy", "Executive summary for stakeholders")
        ),
        STRGTVService(
            id = "srv_2",
            title = "Cloud Migration Strategy",
            category = "Cloud Solutions",
            shortDescription = "Seamless transition of legacy systems to scalable cloud environments.",
            fullDescription = "Embrace the power of the cloud with our tailored migration strategy. We assess your legacy architecture and design a seamless roadmap to AWS, Azure, or Google Cloud, minimizing downtime and optimizing costs.",
            image = "https://qentelli.com/sites/default/files/2024-01/cloud-migration-strategy-banner.png",
            isPopular = true,
            benefits = listOf("Cost optimization", "Enhanced scalability", "Improved disaster recovery", "High availability"),
            stages = listOf("Infrastructure Assessment", "Target Architecture Design", "Pilot Migration", "Full Deployment & Optimization"),
            outcomes = listOf("Cloud-native infrastructure", "Optimized cloud spend", "Zero-downtime transition")
        ),
        STRGTVService(
            id = "srv_3",
            title = "IT Strategy & Consulting",
            category = "IT Strategy",
            shortDescription = "Align your technology roadmap with your core business objectives.",
            fullDescription = "Strategic alignment of IT and business is crucial for modern enterprise success. We provide C-level advisory services to chart a technology roadmap that drives revenue, efficiency, and innovation.",
            image = "https://infystrat.com/assets/images/services/consultation.jpg",
            isPopular = false,
            benefits = listOf("Clear technology roadmap", "Budget optimization", "Alignment with business goals"),
            stages = listOf("Business Goals Review", "Current State Analysis", "Gap Analysis", "Roadmap Development"),
            outcomes = listOf("3-5 Year IT Roadmap", "Resource allocation plan", "Technology stack recommendation")
        ),
        STRGTVService(
            id = "srv_4",
            title = "Digital Transformation Initiative",
            category = "Digital Transformation",
            shortDescription = "End-to-end digitalization of your business processes and customer touchpoints.",
            fullDescription = "Modernize your organization from the ground up. We help you digitize manual processes, implement modern CRM/ERP solutions, and establish a digital-first culture to remain competitive.",
            image = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQ4uIxJTeFOwLxwrLoxx8g-61UsxTGrDp43Ag&s",
            isPopular = true,
            benefits = listOf("Increased operational efficiency", "Better customer experience", "Data-driven decision making"),
            stages = listOf("Digital Readiness Assessment", "Core Systems Modernization", "Process Automation", "Change Management"),
            outcomes = listOf("Automated workflows", "Unified data platforms", "Agile operating model")
        ),
        STRGTVService(
            id = "srv_5",
            title = "IT Infrastructure Audit",
            category = "Infrastructure Audit",
            shortDescription = "Evaluate the health, performance, and scalability of your hardware and networks.",
            fullDescription = "A solid foundation is key. Our infrastructure audit evaluates your servers, networks, and storage to identify bottlenecks, end-of-life hardware, and performance issues.",
            image = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTJiIYFiteymJGorjzTYHote6g4HYfDflkT7A&s",
            isPopular = false,
            benefits = listOf("Identify performance bottlenecks", "Optimize hardware lifespan", "Reduce maintenance costs"),
            stages = listOf("Hardware Inventory", "Network Performance Testing", "Capacity Planning", "Recommendations"),
            outcomes = listOf("Comprehensive infrastructure map", "Upgrade recommendations", "Capacity plan")
        ),
        STRGTVService(
            id = "srv_6",
            title = "Business Process Optimization",
            category = "Process Optimization",
            shortDescription = "Streamline workflows using modern IT solutions and automation.",
            fullDescription = "Eliminate waste and accelerate delivery. We analyze your workflows and implement standard operating procedures combined with IT automation tools to drive efficiency.",
            image = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRg6kgoUbL07dw_0zt2N0N7oZAvBianu9WX5g&s",
            isPopular = false,
            benefits = listOf("Reduced operational costs", "Faster time-to-market", "Minimized human error"),
            stages = listOf("Process Mapping", "Bottleneck Identification", "Tool Selection", "Implementation"),
            outcomes = listOf("Optimized workflows", "Standard Operating Procedures (SOPs)", "Automation scripts")
        ),
        STRGTVService(
            id = "srv_7",
            title = "Cloud Native Development",
            category = "Cloud Solutions",
            shortDescription = "Build scalable, resilient applications designed specifically for the cloud.",
            fullDescription = "Leverage microservices, containers, and serverless architectures to build applications that scale infinitely and deploy rapidly.",
            image = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTUHZwlRRS7kIp2GDXxIl-vpVgmpgbw89NFBg&s",
            isPopular = true,
            benefits = listOf("Rapid deployment", "Infinite scalability", "Resilient architecture"),
            stages = listOf("Architecture Design", "Development", "CI/CD Pipeline Setup", "Deployment"),
            outcomes = listOf("Production-ready cloud app", "Automated deployment pipelines")
        ),
        STRGTVService(
            id = "srv_8",
            title = "Zero Trust Security Implementation",
            category = "Cybersecurity",
            shortDescription = "Adopt a 'never trust, always verify' security model across your enterprise.",
            fullDescription = "Protect your assets by assuming breaches are inevitable. We design and implement Zero Trust architectures encompassing identity, devices, networks, and data.",
            image = "https://arcticit.com/wp-content/uploads/2024/04/Zero-Trust-Security-diagram.jpg",
            isPopular = false,
            benefits = listOf("Reduced attack surface", "Better access control", "Compliance enablement"),
            stages = listOf("Asset Inventory", "Identity Management Integration", "Micro-segmentation", "Continuous Monitoring Setup"),
            outcomes = listOf("Zero Trust Architecture implementation", "Identity Access Management (IAM) setup")
        ),
        STRGTVService(
            id = "srv_9",
            title = "Data Engineering & Analytics",
            category = "Digital Transformation",
            shortDescription = "Transform raw data into actionable business intelligence.",
            fullDescription = "Unlock the value of your data. We build robust data pipelines, data warehouses, and interactive dashboards to empower data-driven decisions.",
            image = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSrlCD7bQVRRiCChOT9gZILdMqdcvIHh5iITQ&s",
            isPopular = true,
            benefits = listOf("Real-time insights", "Single source of truth", "Predictive capabilities"),
            stages = listOf("Data Source Identification", "ETL Pipeline Creation", "Data Warehouse Setup", "Dashboard Development"),
            outcomes = listOf("Automated data pipelines", "BI Dashboards", "Data governance framework")
        ),
        STRGTVService(
            id = "srv_10",
            title = "Disaster Recovery Planning",
            category = "Infrastructure Audit",
            shortDescription = "Ensure business continuity with robust disaster recovery strategies.",
            fullDescription = "Prepare for the worst. We design and test disaster recovery and business continuity plans to ensure your critical systems can be restored rapidly after a disruption.",
            image = "https://staticfiles.acronis.com/images/blog-cover/cd5e2dfc776c50df38b1088872c68188.png",
            isPopular = false,
            benefits = listOf("Minimized downtime", "Data preservation", "Regulatory compliance"),
            stages = listOf("Risk Assessment", "RTO/RPO Definition", "DR Strategy Design", "Testing & Training"),
            outcomes = listOf("Documented DR plan", "Tested recovery scripts")
        ),
        STRGTVService(
            id = "srv_11",
            title = "M&A IT Due Diligence",
            category = "IT Strategy",
            shortDescription = "Evaluate the technology landscape of potential acquisition targets.",
            fullDescription = "Make informed investment decisions. Our experts assess the IT systems, software architecture, and security posture of target companies to identify risks and integration costs.",
            image = "https://images.bannerbear.com/direct/4mGpW3zwpg0ZK0AxQw/requests/000/087/279/912/BjdZ0l7VAYAbJ22vz3Kn1DLqe/99abc64a13519fa7be1d362452e8a3ce6a8c5d3d.jpg",
            isPopular = false,
            benefits = listOf("Risk mitigation", "Accurate valuation", "Clear integration roadmap"),
            stages = listOf("Initial Scoping", "Deep Dive Assessment", "Cost Estimation", "Final Reporting"),
            outcomes = listOf("Comprehensive due diligence report", "Integration cost estimation")
        ),
        STRGTVService(
            id = "srv_12",
            title = "Managed IT Services",
            category = "Process Optimization",
            shortDescription = "Outsource your IT operations to our team of experts.",
            fullDescription = "Focus on your core business while we handle your IT. We provide 24/7 monitoring, helpdesk support, and proactive maintenance for your entire infrastructure.",
            image = "https://www.softwebsolutions.com/wp-content/uploads/2020/06/managed-service.jpg",
            isPopular = true,
            benefits = listOf("Predictable IT costs", "Expert support", "Proactive maintenance"),
            stages = listOf("Onboarding", "Knowledge Transfer", "Service Transition", "Ongoing Support"),
            outcomes = listOf("Service Level Agreement (SLA)", "Monthly performance reports")
        )
    )

    val cases = listOf(
        TVCase(
            id = "case_1",
            title = "Global Bank Cloud Migration",
            category = "Cloud Solutions",
            clientType = "Financial Services",
            summary = "Migrated legacy on-premise core banking systems to AWS with zero downtime.",
            challenge = "The client struggled with escalating hardware maintenance costs and inability to scale their legacy monolithic applications during peak transaction times.",
            solution = "Titan Ventures architected a hybrid-cloud strategy, refactoring key services into microservices and utilizing AWS EKS for orchestration.",
            result = "Achieved 40% reduction in infrastructure costs, 99.999% uptime, and the ability to deploy new features 3x faster.",
            image = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRt67Xb9ZkHkdzqDl_cLojTU38QRn8c0KtCug&s"
        ),
        TVCase(
            id = "case_2",
            title = "Healthcare Provider Security Overhaul",
            category = "Cybersecurity",
            clientType = "Healthcare",
            summary = "Implemented Zero Trust architecture to secure patient data and achieve HIPAA compliance.",
            challenge = "Following a minor breach, the provider needed an immediate upgrade to their security posture across 50+ clinics to protect sensitive patient records.",
            solution = "We deployed a Zero Trust model, mandated MFA across all endpoints, segmented internal networks, and established a 24/7 Security Operations Center (SOC).",
            result = "Zero breaches in the following 3 years, successful HIPAA recertification without findings, and simplified secure remote access for doctors.",
            image = "https://datamateindia.com/wp-content/uploads/2025/02/healthcare-industry-software-1024x683.jpeg"
        ),
        TVCase(
            id = "case_3",
            title = "Retail Chain Digital Transformation",
            category = "Digital Transformation",
            clientType = "Retail",
            summary = "Unified physical and digital data streams to enable omnichannel customer experiences.",
            challenge = "Siloed data between physical POS systems and the e-commerce platform prevented personalized marketing and led to inventory mismatches.",
            solution = "Implemented a centralized Data Lake on Google Cloud Platform, integrating POS, e-commerce, and CRM data via real-time streaming pipelines.",
            result = "Increased cross-channel sales by 22%, reduced stockouts by 15%, and launched a highly successful personalized loyalty program.",
            image = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcT3I62nXB4sEHMUQ4iNM-Qzqoy5HYt9RA4v5w&s"
        ),
        TVCase(
            id = "case_4",
            title = "Manufacturing Supply Chain Optimization",
            category = "Process Optimization",
            clientType = "Manufacturing",
            summary = "Automated manual supply chain tracking using IoT and integrated ERP solutions.",
            challenge = "Manual tracking of raw materials led to production delays and high waste due to inaccurate inventory forecasting.",
            solution = "Deployed IoT tracking sensors across the supply chain, feeding real-time data into a newly modernized ERP system with automated re-ordering rules.",
            result = "Reduced material waste by 30%, improved on-time delivery from 82% to 96%, and saved 500+ manual labor hours monthly.",
            image = "https://media.licdn.com/dms/image/v2/D5612AQH1Ws-XqoAyDg/article-cover_image-shrink_720_1280/article-cover_image-shrink_720_1280/0/1696480869345?e=2147483647&v=beta&t=DRh1Dfn2_vP11aYARgqx_5NQXmqEx2y8uAyJCmNP6RE"
        ),
        TVCase(
            id = "case_5",
            title = "Tech Startup IT Strategy",
            category = "IT Strategy",
            clientType = "Technology",
            summary = "Defined a scalable technology roadmap for a rapidly growing Series B startup.",
            challenge = "Rapid growth resulted in immense technical debt, slowing down feature development and causing system instability.",
            solution = "Conducted a deep architectural review, established robust CI/CD pipelines, and provided a 2-year technology roadmap aligned with their scaling targets.",
            result = "Accelerated release cycles from bi-weekly to daily, stabilized the platform (handling 5x traffic), and successfully positioned them for Series C funding.",
            image = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRBGVUvhYyZSAOy3CrCuIXWiDj3Kx4m1dTdEg&s"
        ),
        TVCase(
            id = "case_6",
            title = "Logistics Firm Infrastructure Audit",
            category = "Infrastructure Audit",
            clientType = "Logistics",
            summary = "Comprehensive audit and modernization of a global logistics network.",
            challenge = "Frequent network outages across their 20 international distribution centers hampered real-time package tracking.",
            solution = "Performed a global network audit, identified single points of failure, and designed a highly resilient SD-WAN architecture.",
            result = "Eliminated network-related downtime, reduced telecom costs by 18%, and improved tracking dashboard latency by 60%.",
            image = "https://filtranslogistica.com/wp-content/uploads/2021/11/5.png"
        )
    )

    val articles = listOf(
        TVArticle(
            id = "art_1",
            title = "Top IT Trends Shaping Business in 2026",
            topic = "Technology Trends",
            summary = "From AI-driven automation to quantum-safe cryptography, discover the technologies redefining enterprise operations this year.",
            content = "As we move deeper into 2026, the convergence of AI, edge computing, and advanced connectivity is fundamentally altering the business landscape...\n\n1. AI-Driven Autonomous Operations: AI has moved beyond analytics to autonomous decision-making...\n\n2. Quantum-Safe Cryptography: With quantum computing advancing rapidly, enterprises are actively upgrading their encryption...\n\n3. Edge Computing Expansion: Processing data closer to the source is becoming critical for IoT and real-time applications...\n\nStaying ahead of these trends is no longer optional; it's a survival imperative.",
            image = "https://soti.net/media/ehxmfnom/top-tech-trends-to-watch-in-2026-blog-banner.webp",
            publishedAt = "2026-03-10"
        ),
        TVArticle(
            id = "art_2",
            title = "How to Prepare Your Company for Cloud Transformation",
            topic = "Cloud Solutions",
            summary = "A practical, step-by-step guide to assessing your readiness and planning a successful cloud migration.",
            content = "Migrating to the cloud is a complex journey that requires meticulous planning. Without it, companies risk budget overruns and operational disruption...\n\nStep 1: Conduct a Cloud Readiness Assessment. Understand what you currently have and what can be moved.\n\nStep 2: Define the Architecture. Will you use hybrid, multi-cloud, or public cloud?\n\nStep 3: Focus on Security and Compliance. The cloud is secure, but you must configure it correctly.\n\nStep 4: Execute in Phases. Start with non-critical workloads to build confidence.\n\nBy following these steps, you minimize risk and maximize the ROI of your cloud investment.",
            image = "https://src.n-ix.com/uploads/2024/10/17/80aa7030-3dc6-4243-a126-56170548ae15.webp",
            publishedAt = "2026-02-28"
        ),
        TVArticle(
            id = "art_3",
            title = "The True Cost of Technical Debt (And How to Pay It Down)",
            topic = "IT Strategy",
            summary = "Understand how taking shortcuts today can stifle your innovation tomorrow, and learn strategies for managing technical debt.",
            content = "Technical debt is the implied cost of additional rework caused by choosing an easy, limited solution now instead of a better approach that would take longer...\n\nWhy it matters: High technical debt slows down development velocity, decreases morale, and increases the risk of system failures.\n\nStrategies to manage it:\n- Acknowledge and Track It: Keep technical debt visible in your issue tracker.\n- Dedicate Time: Allocate 15-20% of every sprint exclusively for paying down debt.\n- Set Coding Standards: Prevent new debt by enforcing strict code reviews and automated testing.\n\nTreat technical debt like financial debt: leverage it carefully when needed, but always have a plan to pay it off.",
            image = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTWC95EEiV2h-8ILKrvF2bV8Hz5t_NUqr-vcw&s",
            publishedAt = "2026-01-15"
        )
    )
}
