package gbcorp.c16.strataedge.com.data.mock

import gbcorp.c16.strataedge.com.domain.model.TVArticle
import gbcorp.c16.strataedge.com.domain.model.TVCase
import gbcorp.c16.strataedge.com.domain.model.STRGTVService

object TVMockDataProvider {

    val services = listOf(
        STRGTVService(
            id = "srv_1",
            title = "Strategic Vision Workshop",
            category = "Strategy",
            shortDescription = "A structured executive engagement to define and align your three-year technology direction.",
            fullDescription = "StrataEdge facilitates immersive leadership workshops that produce a clear, actionable technology vision. We challenge assumptions, surface hidden constraints, and synthesize executive input into a unified strategic narrative that drives resource allocation and investment decisions.",
            image = "https://images.unsplash.com/photo-1552664730-d307ca884978?w=800",
            isPopular = true,
            benefits = listOf("Unified executive alignment", "Actionable three-year roadmap", "Prioritized initiative backlog", "Reduced strategy drift"),
            stages = listOf("Pre-workshop discovery interviews", "Half-day facilitated leadership session", "Strategic narrative synthesis", "Board-ready presentation delivery"),
            outcomes = listOf("Executive strategy document", "Prioritized investment framework", "90-day quick-win plan")
        ),
        STRGTVService(
            id = "srv_2",
            title = "Regulatory Compliance Blueprint",
            category = "Compliance",
            shortDescription = "Map, remediate, and sustain compliance across GDPR, ISO 27001, and sector-specific frameworks.",
            fullDescription = "Regulatory exposure is a board-level risk. Our Compliance Blueprint engagement identifies every gap in your data governance, privacy controls, and certification posture — then produces a time-bound remediation plan with measurable milestones and clear ownership.",
            image = "https://images.unsplash.com/photo-1450101499163-c8848c66ca85?w=800",
            isPopular = true,
            benefits = listOf("Complete regulatory gap map", "Reduced audit exposure", "Documented control library", "Certification readiness"),
            stages = listOf("Regulatory landscape mapping", "Controls assessment", "Gap analysis and scoring", "Remediation planning"),
            outcomes = listOf("Compliance gap register", "Remediation roadmap with owners", "Ongoing governance framework")
        ),
        STRGTVService(
            id = "srv_3",
            title = "Intelligence-Led Market Analysis",
            category = "Analytics",
            shortDescription = "Deliver board-ready market intelligence using proprietary data models and competitive benchmarking.",
            fullDescription = "Decision-making without intelligence is guesswork. StrataEdge deploys quantitative market models alongside qualitative competitive research to produce insights that sharpen positioning, reveal white-space opportunities, and validate growth hypotheses at speed.",
            image = "https://images.unsplash.com/photo-1551288049-bebda4e38f71?w=800",
            isPopular = false,
            benefits = listOf("Validated growth hypotheses", "Competitive positioning clarity", "Segmented opportunity maps", "Scenario-tested forecasts"),
            stages = listOf("Scope definition and data sourcing", "Quantitative modelling", "Competitive landscape mapping", "Insight synthesis and presentation"),
            outcomes = listOf("Market opportunity report", "Competitor heat-map", "Strategic recommendation deck")
        ),
        STRGTVService(
            id = "srv_4",
            title = "Enterprise Architecture Audit",
            category = "Architecture",
            shortDescription = "Expose fragility, redundancy, and modernization paths across your entire technology estate.",
            fullDescription = "Legacy complexity slows every initiative and inflates risk. Our architecture audit applies structured analysis to your full technology stack — cloud, on-premise, SaaS, and integration layers — to produce a frank assessment of what to keep, modernize, or retire.",
            image = "https://images.unsplash.com/photo-1517245386807-bb43f82c33c4?w=800",
            isPopular = true,
            benefits = listOf("Full estate visibility", "Identified technical debt hotspots", "Rationalized application portfolio", "Risk-ranked remediation list"),
            stages = listOf("Architecture discovery workshops", "Dependency and integration mapping", "Risk and debt scoring", "Modernization pathway design"),
            outcomes = listOf("Architecture heat-map", "Rationalization report", "Target-state blueprint")
        ),
        STRGTVService(
            id = "srv_5",
            title = "Digital Capability Acceleration",
            category = "Transformation",
            shortDescription = "Embed agile delivery practices and digital tooling to sustain continuous innovation at scale.",
            fullDescription = "Technology initiatives fail when the organization lacks the capability to absorb change. StrataEdge embeds delivery coaches, establishes product-led operating models, and up-skills teams so that your organization can sustain velocity long after the engagement ends.",
            image = "https://images.unsplash.com/photo-1522071820081-009f0129c71c?w=800",
            isPopular = false,
            benefits = listOf("Accelerated time-to-market", "Empowered product teams", "Embedded delivery discipline", "Measurable capability uplift"),
            stages = listOf("Capability maturity assessment", "Operating model design", "Tooling and practice rollout", "Coaching and enablement program"),
            outcomes = listOf("Target operating model", "Capability development plan", "Metrics and governance framework")
        )
    )

    val cases = listOf(
        TVCase(
            id = "case_1",
            title = "FinTech Core Modernization",
            category = "Architecture",
            clientType = "Financial Services",
            summary = "Redesigned a monolithic payment core into event-driven microservices, cutting release cycles from quarterly to weekly.",
            challenge = "A mid-market payment processor was losing clients to faster competitors. Their tightly coupled monolith made every release a multi-week coordination effort with significant regression risk.",
            solution = "StrataEdge mapped the domain model, identified bounded contexts, and designed a phased strangler-fig migration to event-driven microservices on AWS. We embedded delivery coaches to upskill the internal team throughout.",
            result = "Release frequency increased from quarterly to weekly. Incident rate dropped by 62%. The client won two enterprise contracts previously lost on agility grounds.",
            image = "https://images.unsplash.com/photo-1611974789855-9c2a0a7236a3?w=800"
        ),
        TVCase(
            id = "case_2",
            title = "Pharma Compliance Program",
            category = "Compliance",
            clientType = "Pharmaceuticals",
            summary = "Built a sustainable GDPR and GxP compliance program that passed an unannounced regulatory inspection with zero findings.",
            challenge = "Following a merger, the combined entity had inconsistent data governance practices across three jurisdictions, exposing it to significant GDPR and GxP regulatory risk.",
            solution = "We conducted a cross-site compliance audit, unified the control library, established a data protection office function, and delivered targeted training across 1,200 staff.",
            result = "Passed an unannounced regulatory inspection with zero findings. Reduced data-related breach notifications by 78% in the following year.",
            image = "https://images.unsplash.com/photo-1585435557343-3b348031e799?w=800"
        ),
        TVCase(
            id = "case_3",
            title = "Retailer Market Expansion",
            category = "Analytics",
            clientType = "Retail",
            summary = "Used intelligence-led analysis to identify three underserved regional markets, generating £12M in incremental revenue within 18 months.",
            challenge = "A specialty retailer wanted to expand beyond its home market but lacked the data infrastructure to evaluate opportunities with confidence.",
            solution = "StrataEdge built a geospatial opportunity model combining footfall data, competitor density, and demographic segmentation to rank 40 candidate locations.",
            result = "Three high-confidence sites were prioritized. All three exceeded projected first-year revenue by an average of 19%. The analytics platform was retained as a permanent planning tool.",
            image = "https://images.unsplash.com/photo-1441986300917-64674bd600d8?w=800"
        ),
        TVCase(
            id = "case_4",
            title = "Logistics Digital Overhaul",
            category = "Transformation",
            clientType = "Logistics",
            summary = "Transformed manual dispatch and tracking operations into a real-time digital platform serving 200+ routes daily.",
            challenge = "A regional logistics firm managed dispatch and route optimization through spreadsheets and phone calls. Missed deliveries and driver inefficiency were costing an estimated £800K per year.",
            solution = "We designed and oversaw the build of a real-time dispatch platform integrating IoT vehicle tracking, automated route optimization, and a customer notification layer.",
            result = "On-time delivery improved from 74% to 96%. Customer escalations fell by 81%. Annual savings exceeded £900K in the first operational year.",
            image = "https://images.unsplash.com/photo-1586528116311-ad8dd3c8310d?w=800"
        )
    )

    val articles = listOf(
        TVArticle(
            id = "art_1",
            title = "Why Boards Must Own the Technology Agenda",
            topic = "Strategy",
            summary = "Technology is no longer a department function. Boards that delegate it entirely to the CTO are abdicating a fiduciary responsibility.",
            content = "The era of the board nodding through IT budget requests is over. Every major risk on a modern board's agenda — operational resilience, competitive relevance, regulatory exposure, talent retention — is now fundamentally a technology question.\n\nThe boards that are winning are those where the chair can ask a pointed question about cloud concentration risk, where the audit committee understands what a data breach actually costs, and where non-executive directors include at least one person who has shipped a product.\n\nThis does not mean the board should manage technology. It means the board must be equipped to govern it.\n\nStrataEdge recommends three practical steps: First, commission a plain-English technology briefing for every board member — not a vendor pitch, a risk and opportunity map. Second, add a digital literacy module to board induction. Third, ensure the CTO presents directly to the board at least twice a year, not just through the CFO's filter.\n\nThe companies that get this right are not more tech-savvy. They are simply more honest about where value and risk actually live.",
            image = "https://images.unsplash.com/photo-1560472354-b33ff0c44a43?w=800",
            publishedAt = "2026-04-14"
        ),
        TVArticle(
            id = "art_2",
            title = "Compliance as a Competitive Weapon",
            topic = "Compliance",
            summary = "The organizations winning enterprise contracts today are those who turned regulatory burden into a trust signal that competitors cannot quickly replicate.",
            content = "Most organizations treat compliance as a cost of doing business — a minimum bar to clear before moving on to more interesting work. That framing is a strategic error.\n\nIn regulated industries, demonstrable compliance is increasingly a purchase criterion, not a hygiene factor. Enterprise procurement teams now include legal and privacy reviewers who score vendor compliance posture. A SOC 2 Type II report, a clean GDPR audit trail, or a functioning Data Protection Office is not just a legal safeguard — it is a sales enabler.\n\nWe have seen clients use this insight deliberately. One professional services firm we worked with invested in ISO 27001 certification eighteen months before it was required by any client contract. Within a year, they had won three enterprise deals where they were not the lowest-cost bidder — the compliance posture was the differentiator.\n\nThe logic extends further. Organizations with mature compliance programs experience fewer regulatory penalties, faster audit cycles, and lower insurance premiums. The upfront investment pays for itself multiple times over.\n\nThe question for every executive team is not whether to invest in compliance. It is whether to invest early enough to weaponize it.",
            image = "https://images.unsplash.com/photo-1450101499163-c8848c66ca85?w=800",
            publishedAt = "2026-03-28"
        ),
        TVArticle(
            id = "art_3",
            title = "Building a Data-Driven Operating Model",
            topic = "Analytics",
            summary = "Data strategy fails when it stops at the dashboard. The organizations extracting real value have rebuilt how decisions are actually made.",
            content = "Every organization claims to be data-driven. Almost none of them are.\n\nThe tell is simple: if a decision that could be informed by data is still being made on gut instinct or HIPPO (Highest Paid Person's Opinion) dynamics, then the dashboards are decoration.\n\nReal data-driven organizations do not just have better tools. They have redesigned their operating model around the assumption that data is a first-class input to every significant decision. That means different things at different levels.\n\nAt the board level, it means performance metrics that matter — not vanity numbers, but leading indicators tied to strategic outcomes. At the management level, it means decision rights that explicitly reference data thresholds. At the team level, it means analysts embedded in delivery teams rather than siloed in a central function.\n\nStrataEdge's approach is to start with decisions, not data. We identify the ten most consequential decisions made in an organization each quarter, map the data that should inform them, and work backwards to the infrastructure needed to make that data available in time to be useful.\n\nThe result is a data capability that drives actual decisions — not one that produces reports nobody reads.",
            image = "https://images.unsplash.com/photo-1551288049-bebda4e38f71?w=800",
            publishedAt = "2026-02-12"
        )
    )
}
