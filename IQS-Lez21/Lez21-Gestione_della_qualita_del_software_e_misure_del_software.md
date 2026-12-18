Ingegneria del Software e Qualità del Software
a.a. 2026-2027
Gestione della qualità del software e misure del software
Prof. Luca Mainetti
Università del Salento

Quality management
by Ian Sommerville
Creative Commons License, Attribution 2.5
UK:Scotland
© Ian Sommerville 2018

Covered topics
! Software quality
! Software standards
! Reviews and inspections
! Quality management and agile development
! Software measurement
Gestione qualità e misure del software 3 Luca Mainetti

Software quality management
! Concerned with ensuring that the required level of quality is
achieved in a software product.
! Three principal concerns:
– At the organizational level, quality management is concerned with
establishing a framework of organizational processes and standards
that will lead to high-quality software.
– At the process level, quality management involves the application of
specific quality processes and checking that these planned
processes have been followed.
– At the project level, quality management is also concerned with
establishing a quality plan for a project. The quality plan should set
out the quality goals for the project and define what processes and
standards are to be used.
Gestione qualità e misure del software 4 Luca Mainetti

Quality management activities
! Quality management provides an independent check on the
software development process.
! The quality management process checks the project
deliverables to ensure that they are consistent with
organizational standards and goals
! The quality team should be independent from the
development team so that they can take an objective view
of the software. This allows them to report on software
quality without being influenced by software development
issues.
Gestione qualità e misure del software 5 Luca Mainetti

Quality management and software development
Software development
|     | D1  | D2  | D3  | D4  | D5  |
| --- | --- | --- | --- | --- | --- |
process
Quality management
process
Standards and Quality
Quality review reports
procedures plan
| Gestione qualità e misure del software |     | 6   |     |     | Luca Mainetti |
| -------------------------------------- | --- | --- | --- | --- | ------------- |

Quality planning
! A quality plan sets out the desired product qualities and how
these are assessed and defines the most significant quality
attributes.
! The quality plan should define the quality assessment
process.
! It should set out which organisational standards should be
applied and, where necessary, define new standards to be
used.
Gestione qualità e misure del software 7 Luca Mainetti

Quality plans
! Quality plan structure
– Product introduction;
– Product plans;
– Process descriptions;
– Quality goals;
– Risks and risk management.
! Quality plans should be short, succinct documents
– If they are too long, no-one will read them.
Gestione qualità e misure del software 8 Luca Mainetti

Scope of quality management
! Quality management is particularly important for large,
complex systems. The quality documentation is a record of
progress and supports continuity of development as the
development team changes.
! For smaller systems, quality management needs less
documentation and should focus on establishing a quality
culture.
! Techniques have to evolve when agile development is
used.
Gestione qualità e misure del software 9 Luca Mainetti

Software quality
Gestione qualità e misure del software Luca Mainetti

Software quality
! Quality, simplistically, means that a product should meet its
specification.
! This is problematical for software systems
– There is a tension between customer quality requirements
(efficiency, reliability, etc.) and developer quality requirements
(maintainability, reusability, etc.);
– Some quality requirements are difficult to specify in an unambiguous
way;
– Software specifications are usually incomplete and often
inconsistent.
! The focus may be ‘fitness for purpose’ rather than
specification conformance.
Gestione qualità e misure del software 11 Luca Mainetti

Software fitness for purpose
! Has the software been properly tested?
! Is the software sufficiently dependable to be put into use?
! Is the performance of the software acceptable for normal
use?
! Is the software usable?
! Is the software well-structured and understandable?
! Have programming and documentation standards been
followed in the development process?
Gestione qualità e misure del software 12 Luca Mainetti

Non-functional characteristics
! The subjective quality of a software system is largely based
on its non-functional characteristics.
! This reflects practical user experience – if the software’s
functionality is not what is expected, then users will often
just work around this and find other ways to do what they
want to do.
! However, if the software is unreliable or too slow, then it is
practically impossible for them to achieve their goals.
Gestione qualità e misure del software 13 Luca Mainetti

Software quality attributes
| Safety                                 | Understandability |     | Portability  |               |
| -------------------------------------- | ----------------- | --- | ------------ | ------------- |
| Security                               | Testability       |     | Usability    |               |
| Reliability                            | Adaptability      |     | Reusability  |               |
| Resilience                             | Modularity        |     | Efficiency   |               |
| Robustness                             | Complexity        |     | Learnability |               |
| Gestione qualità e misure del software |                   | 14  |              | Luca Mainetti |

Quality conflicts
! It is not possible for any system to be optimized for all of
these attributes – for example, improving robustness may
lead to loss of performance.
! The quality plan should therefore define the most important
quality attributes for the software that is being developed.
! The plan should also include a definition of the quality
assessment process, an agreed way of assessing whether
some quality, such as maintainability or robustness, is
present in the product.
Gestione qualità e misure del software 15 Luca Mainetti

Process and product quality
! The quality of a developed product is influenced by the
quality of the production process.
! This is important in software development as some product
quality attributes are hard to assess.
! However, there is a very complex and poorly understood
relationship between software processes and product
quality.
– The application of individual skills and experience is particularly
important in software development;
– External factors such as the novelty of an application or the need for
an accelerated development schedule may impair product quality.
Gestione qualità e misure del software 16 Luca Mainetti

Process-based quality
|     | Develop | Assess product |     |     |
| --- | ------- | -------------- | --- | --- |
Define process
|     | product |     | quality |     |
| --- | ------- | --- | ------- | --- |
No Yes
|                                        | Improve |     | Quality | Standardize   |
| -------------------------------------- | ------- | --- | ------- | ------------- |
|                                        | process |     | OK      | process       |
| Gestione qualità e misure del software |         | 17  |         | Luca Mainetti |

Quality culture
! Quality managers should aim to develop a ‘quality culture’
where everyone responsible for software development is
committed to achieving a high level of product quality.
! They should encourage teams to take responsibility for the
quality of their work and to develop new approaches to
quality improvement.
! They should support people who are interested in the
intangible aspects of quality and encourage professional
behavior in all team members.
Gestione qualità e misure del software 18 Luca Mainetti

Software standards
Gestione qualità e misure del software Luca Mainetti

Software standards
! Standards define the required attributes of a product or
process. They play an important role in quality
management.
! Standards may be international, national, organizational or
project standards.
Gestione qualità e misure del software 20 Luca Mainetti

Importance of standards
! Encapsulation of best practices avoids repetition of past
mistakes.
They are a framework for defining what quality means in a
!
particular setting i.e. that organization’s view of quality.
| ! They provide continuity - | new staff can understand the  |     |
| --------------------------- | ----------------------------- | --- |
organisation by understanding the standards that are used.
| Gestione qualità e misure del software | 21  | Luca Mainetti |
| -------------------------------------- | --- | ------------- |

Product and process standards
! Product standards
– Apply to the software product being developed. They include
document standards, such as the structure of requirements
documents, documentation standards, such as a standard comment
header for an object class definition, and coding standards, which
define how a programming language should be used.
! Process standards
– These define the processes that should be followed during software
development. Process standards may include definitions of
specification, design and validation processes, process support tools
and a description of the documents that should be written during
these processes.
Gestione qualità e misure del software 22 Luca Mainetti

Product and process standards
| Product                                | standards |     | Process        | standards |          |               |
| -------------------------------------- | --------- | --- | -------------- | --------- | -------- | ------------- |
| Design review form                     |           |     | Design         | review    | conduct  |               |
| Requirements document                  |           |     | Submission     |           | of new   | code for      |
| structure                              |           |     | system         | building  |          |               |
| Method header format                   |           |     | Version        | release   | process  |               |
| Java programming style                 |           |     | Project        | plan      | approval | process       |
| Project plan format                    |           |     | Change         | control   | process  |               |
| Change request form                    |           |     | Test recording |           | process  |               |
| Gestione qualità e misure del software |           | 23  |                |           |          | Luca Mainetti |

Problems with standards
! They may not be seen as relevant and up-to-date by
software engineers.
! They often involve too much bureaucratic form filling.
! If they are unsupported by software tools, tedious form
filling work is often involved to maintain the documentation
associated with the standards.
Gestione qualità e misure del software 24 Luca Mainetti

Standards development
! Involve practitioners in development. Engineers should
understand the rationale underlying a standard.
! Review standards and their usage regularly.
Standards can quickly become outdated and this reduces
their credibility amongst practitioners.
! Detailed standards should have specialized tool support.
Excessive clerical work is the most significant complaint
against standards.
– Web-based forms are not good enough.
Gestione qualità e misure del software 25 Luca Mainetti

ISO 9001 standards framework
! An international set of standards that can be used as a
basis for developing quality management systems.
! ISO 9001, the most general of these standards, applies to
organizations that design, develop and maintain products,
including software.
! The ISO 9001 standard is a framework for developing
software standards.
– It sets out general quality principles, describes quality processes in
general and lays out the organizational standards and procedures
that should be defined. These should be documented in an
organizational quality manual.
Gestione qualità e misure del software 26 Luca Mainetti

ISO 9001 core processes
Supplier
|     | Business | Design and  |     | Business   |            |
| --- | -------- | ----------- | --- | ---------- | ---------- |
|     |          | development |     | management | management |
acquisition
Product
Supporting
delivery processes processes
|     | Production and |     |     | Configuration | Inventory |
| --- | -------------- | --- | --- | ------------- | --------- |
Test
|     | delivery |     |     | management | management |
| --- | -------- | --- | --- | ---------- | ---------- |
Service and
support
| Gestione qualità e misure del software |     |     | 27  |     | Luca Mainetti |
| -------------------------------------- | --- | --- | --- | --- | ------------- |

ISO 9001 and quality management
ISO 9001
quality models
instantiated as
documents
|     |              | Organization       |     |              | Organization    |
| --- | ------------ | ------------------ | --- | ------------ | --------------- |
|     |              | quality manual     |     |              | quality process |
|     |              | is used to develop |     |              | instantiated as |
|     | Project 1    | Project 2          |     | Project 3    | Project quality |
|     | quality plan | quality plan       |     | quality plan | management      |
Supports
| Gestione qualità e misure del software |     |     | 28  |     | Luca Mainetti |
| -------------------------------------- | --- | --- | --- | --- | ------------- |

ISO 9001 certification
! Quality standards and procedures should be documented in
an organisational quality manual.
! An external body may certify that an organisation’s quality
manual conforms to ISO 9000 standards.
! Some customers require suppliers to be ISO 9000 certified
although the need for flexibility here is increasingly
recognised.
Gestione qualità e misure del software 29 Luca Mainetti

Software quality and ISO9001
! The ISO 9001 certification is inadequate because it defines
quality to be the conformance to standards.
! It takes no account of quality as experienced by users of the
software. For example, a company could define test
coverage standards specifying that all methods in objects
must be called at least once.
! Unfortunately, this standard can be met by incomplete
software testing that does not include tests with different
method parameters. So long as the defined testing
procedures are followed and test records maintained, the
company could be ISO 9001 certified.
Gestione qualità e misure del software 30 Luca Mainetti

Consortium for Information & Software Quality
(CISQ)
! The CISQ was co-founded by OMG and the Software
Engineering Institute at Carnegie Mellon University in 2010.
! The CISQ goals:
– Develop standards that automate software quality measurement
– Promote and sustain secure, reliable, and trustworthy software
– Share insight into software standards development
– Create cross-industry software quality weaknesses and definitions
– Educate, evolve, and refine software standard deployment and
adoption
! CISQ provides an open-source set of software coding
standards for: Reliability, Security, Performance Efficiency,
and Maintainability.
Gestione qualità e misure del software 31 Luca Mainetti

ISO 5055
! ISO 5055 is an ISO standard for the quality of a software system by
analyzing its internal construction to detect structural weaknesses
! For CIOs/CSOs:
– Evaluate the risk in their various applications and allocate resources to
those most requiring correction
– Assess the level of technical debt in their applications and estimate their
future cost of ownership
– Determine whether improvements in their development practices are
producing higher quality, less risky code
! For software engineers:
– Evaluate the source code they are submitting to a build
– Learn about critical weaknesses they must avoid creating in their sources
– Become certified as a 'Dependable Developer' by demonstrating knowledge
of the weaknesses in ISO 5055
Gestione qualità e misure del software 32 Luca Mainetti

ISO 5055 (cont.)
SOFTWARE QUALITY  CODING PRACTICES UNIT  ARCHITECTURAL PRACTICES
|     | CHARACTERISTIC | LEVEL |     | SYSTEM LEVEL |     |
| --- | -------------- | ----- | --- | ------------ | --- |
RELIABILITY • Protecting state in multi- • Multi-layer design
|     |     | threaded environments          |     | compliance                  |     |
| --- | --- | ------------------------------ | --- | --------------------------- | --- |
|     |     | • Safe use of inheritance and  |     | • Software manages data     |     |
|     |     | polymorphism                   |     | integrity and consistency   |     |
|     |     | Resource bounds                |     | Exception handling through  |     |
|     |     | •                              |     | •                           |     |
|     |     | management, Complex code       |     | transactions                |     |
|     |     | Managing allocated             |     | Class architecture          |     |
|     |     | •                              |     | •                           |     |
|     |     | resources, Timeouts            |     | compliance                  |     |
PERFORMANCE  • Compliance with Object- • Appropriate interactions with
|     | EFFICIENCY | Oriented best practices      |     | expensive or remote               |     |
| --- | ---------- | ---------------------------- | --- | --------------------------------- | --- |
|     |            | • Compliance with SQL best   |     | resources                         |     |
|     |            | practices                    |     | • Data access performance         |     |
|     |            | • Expensive computations in  |     | and data management               |     |
|     |            | loops                        |     | • Memory, network and disk        |     |
|     |            | • Static connections versus  |     | space management                  |     |
|     |            | connection pools             |     | • Centralized handling of client  |     |
|     |            | • Compliance with garbage    |     | requests                          |     |
|     |            | collection best practices    |     | Use of middle tier                |     |
•
components vs.
procedures/DB functions
| Gestione qualità e misure del software |     |     | 33  |     | Luca Mainetti |
| -------------------------------------- | --- | --- | --- | --- | ------------- |

ISO 5055 (cont.)
SOFTWARE QUALITY  CODING PRACTICES UNIT  ARCHITECTURAL PRACTICES
|     | CHARACTERISTIC | LEVEL              |     | SYSTEM LEVEL     |     |
| --- | -------------- | ------------------ | --- | ---------------- | --- |
|     | SECURITY       | Use of hard-coded  |     | Input validation |     |
|     |                | •                  |     | •                |     |
|     |                | credentials        |     | SQL injection    |     |
•
|     |     | Buffer overflows                |     | Cross-site scripting             |     |
| --- | --- | ------------------------------- | --- | -------------------------------- | --- |
|     |     | •                               |     | •                                |     |
|     |     | Missing initialization          |     | Failure to use vetted libraries  |     |
|     |     | •                               |     | •                                |     |
|     |     | • Improper validation of array  |     | or frameworks                    |     |
|     |     | index                           |     | • Secure architecture design     |     |
|     |     | • Improper locking              |     | compliance                       |     |
• Uncontrolled format string
MAINTAINABILITY Unstructured and duplicated  Duplicated business logic
|     |     | •    |     | •                        |     |
| --- | --- | ---- | --- | ------------------------ | --- |
|     |     | code |     | Compliance with initial  |     |
•
|     |     | High cyclomatic complexity |     | architecture design |     |
| --- | --- | -------------------------- | --- | ------------------- | --- |
•
|     |     | Controlled level of dynamic  |     | Strict hierarchy of calling        |     |
| --- | --- | ---------------------------- | --- | ---------------------------------- | --- |
|     |     | •                            |     | •                                  |     |
|     |     | coding                       |     | between architectural layers       |     |
|     |     | • Over-parameterization of   |     | • Excessive horizontal layers      |     |
|     |     | methods                      |     | • Excessive multi-tier fan-in/fan- |     |
|     |     | • Hard coding of literals    |     | out                                |     |
• Excessive component size
| Gestione qualità e misure del software |     |     | 34  |     | Luca Mainetti |
| -------------------------------------- | --- | --- | --- | --- | ------------- |

Reviews and inspections
Gestione qualità e misure del software Luca Mainetti

Reviews and inspections
! A group examines part or all of a process or system and its
documentation to find potential problems.
! Software or documents may be 'signed off' at a review
which signifies that progress to the next development stage
has been approved by management.
! There are different types of review with different objectives
– Inspections for defect removal (product);
– Reviews for progress assessment (product and process);
– Quality reviews (product and standards).
Gestione qualità e misure del software 36 Luca Mainetti

Quality reviews
! A group of people carefully examine part or all of a software
system and its associated documentation.
! Code, designs, specifications, test plans, standards, etc.
can all be reviewed.
! Software or documents may be 'signed off' at a review
which signifies that progress to the next development stage
has been approved by management.
Gestione qualità e misure del software 37 Luca Mainetti

Phases in the review process
! Pre-review activities
– Pre-review activities are concerned with review planning and review
preparation
! The review meeting
– During the review meeting, an author of the document or program
being reviewed should ‘walk through’ the document with the review
team.
! Post-review activities
– These address the problems and issues that have been raised
during the review meeting.
Gestione qualità e misure del software 38 Luca Mainetti

The software review process
Error
Planning
correction
Individual
Review
Follow-up
preparation
meeting
checks
Group Improvement
preparation
Pre-review activities Post-review activities
Gestione qualità e misure del software 39 Luca Mainetti

Distributed reviews
! The processes suggested for reviews assume that the
review team has a face-to-face meeting to discuss the
software or documents that they are reviewing.
! However, project teams are now often distributed,
sometimes across countries or continents, so it is
impractical for team members to meet face to face.
! Remote reviewing can be supported using shared
documents where each review team member can annotate
the document with their comments.
Gestione qualità e misure del software 40 Luca Mainetti

Program inspections
! These are peer reviews where engineers examine the
source of a system with the aim of discovering anomalies
and defects.
! Inspections do not require execution of a system so may be
used before implementation.
! They may be applied to any representation of the system
(requirements, design, configuration data, test data, etc.).
! They have been shown to be an effective technique for
discovering program errors.
Gestione qualità e misure del software 41 Luca Mainetti

Inspection checklists
! Checklist of common errors should be used to drive the
inspection.
! Error checklists are programming language dependent and
reflect the characteristic errors that are likely to arise in the
language.
! In general, the 'weaker' the type checking, the larger the
checklist.
! Examples: Initialisation, Constant naming, loop termination,
array bounds, etc.
Gestione qualità e misure del software 42 Luca Mainetti

An inspection checklist (a)
| Fault class |     | Inspection | check |     |     |     |     |     |     |     |     |
| ----------- | --- | ---------- | ----- | --- | --- | --- | --- | --- | --- | --- | --- |
Data faults • Are all program variables initialized before their values are used?
|     |     | • Have | all constants |     | been |     | named? |     |     |     |     |
| --- | --- | ------ | ------------- | --- | ---- | --- | ------ | --- | --- | --- | --- |
• Should the upper bound of arrays be equal to the size of the array or
|     |     | Size | -1? |     |     |     |     |     |     |     |     |
| --- | --- | ---- | --- | --- | --- | --- | --- | --- | --- | --- | --- |
• If character strings are used, is a delimiter explicitly assigned?
|     |     | • Is | there any | possibility |     | of  | buffer | overflow? |     |     |     |
| --- | --- | ---- | --------- | ----------- | --- | --- | ------ | --------- | --- | --- | --- |
Control faults • For each conditional statement, is the condition correct?
|     |     | • Is  | each loop        | certain |            | to terminate? |           |     |                 |     |      |
| --- | --- | ----- | ---------------- | ------- | ---------- | ------------- | --------- | --- | --------------- | --- | ---- |
|     |     | • Are | compound         |         | statements |               | correctly |     | bracketed?      |     |      |
|     |     | • In  | case statements, |         |            | are all       | possible  |     | cases accounted |     | for? |
• If a break is required after each case in case statements, has it been
included?
| Input/output | faults | • Are | all input | variables |     | used? |     |     |     |     |     |
| ------------ | ------ | ----- | --------- | --------- | --- | ----- | --- | --- | --- | --- | --- |
• Are all output variables assigned a value before they are output?
|                                        |     | • Can | unexpected |     | inputs | cause |     | corruption? |     |               |     |
| -------------------------------------- | --- | ----- | ---------- | --- | ------ | ----- | --- | ----------- | --- | ------------- | --- |
| Gestione qualità e misure del software |     |       |            |     | 43     |       |     |             |     | Luca Mainetti |     |

An inspection checklist (b)
| Fault class | Inspection | check |     |     |     |     |     |     |     |     |     |
| ----------- | ---------- | ----- | --- | --- | --- | --- | --- | --- | --- | --- | --- |
Interface faults • Do all function and method calls have the correct number of
parameters?
|     | • Do  | formal     | and        | actual | parameter |        | types   |            | match? |      |          |
| --- | ----- | ---------- | ---------- | ------ | --------- | ------ | ------- | ---------- | ------ | ---- | -------- |
|     | • Are | the        | parameters |        | in the    | right  | order?  |            |        |      |          |
|     | • If  | components |            | access |           | shared | memory, |            | do     | they | have the |
|     | same  | model      | of         | the    | shared    | memory |         | structure? |        |      |          |
Storage management faults If a linked structure is modified, have all links been correctly
•
reassigned?
|     | • If | dynamic | storage |     | is  | used, | has | space |     | been | allocated |
| --- | ---- | ------- | ------- | --- | --- | ----- | --- | ----- | --- | ---- | --------- |
correctly?
• Is space explicitly deallocated after it is no longer required?
Exception management  • Have all possible error conditions been taken into account?
faults
| Gestione qualità e misure del software |     |     | 44  |     |     |     |     |     | Luca Mainetti |     |     |
| -------------------------------------- | --- | --- | --- | --- | --- | --- | --- | --- | ------------- | --- | --- |

CMM (Capability Maturity Model)
Gestione qualità e misure del software Luca Mainetti

Capability Maturity Model
! CMM developed by the Software Engineering
Institute to help organizations which develop
software to improve their software processes.
AND
! To help organizations which acquire software to
assess the quality of their contractors.
Gestione qualità e misure del software 46 Luca Mainetti

Maturity
! Immature organization:
– Processes are improvised during the course of a project
to resolve unanticipated crises.
– Products often delivered late and their quality is
questionable
! Mature organization:
– Organization-wide standard approach to software
processes, known and accepted by all engineers.
– Focus on continuous improvement both in performance
and product quality.
Gestione qualità e misure del software 47 Luca Mainetti

CMMI Models within the CMM Framework
! Models:
– Systems Engineering + Software Engineering (SE/SW)
– Systems Engineering + Software Engineering + Integrated Product and
Process Development (IPPD)
– Systems Engineering + Software Engineering + Integrated Product and
Process Development + Supplier Sourcing (SS)
– Software Engineering only
! Representation options: Staged, Continuous
! The CMMI definition of “Systems Engineering”
“The interdisciplinary approach governing the total technical and
managerial effort required to transform a set of customer needs,
expectations and constraints into a product solution and to support that
solution throughout the product’s life.” This includes both hardware and
software
Gestione qualità e misure del software 48 Luca Mainetti

CMMI Staged Representation - 5 Maturity Levels
Process performance continually
Level 5
improved through incremental
and innovative technological
Optimizing
improvements.
y
t Level 4
i
r
u
a t Processes are controlled using statistical
M Quantitatively
and other quantitative techniques.
s Managed
s
e
c
o
Level 3
r
P
Processes are well characterized and understood.
Processes, standards, procedures, tools, etc. are
Defined
defined at the organizational (Organization X )
level. Proactive.
Level 2
Processes are planned, documented, performed,
Managed
monitored, and controlled at the project level. Often
reactive.
Level 1
Processes are unpredictable, poorly controlled, reactive.
Initial
Gestione qualità e misure del software 49 Luca Mainetti

Quality management and agile development
Gestione qualità e misure del software Luca Mainetti

Quality management and agile development
! Quality management in agile development is informal rather
than document-based.
! It relies on establishing a quality culture, where all team
members feel responsible for software quality and take
actions to ensure that quality is maintained.
! The agile community is fundamentally opposed to what it
sees as the bureaucratic overheads of standards-based
approaches and quality processes as embodied in ISO
9001.
Gestione qualità e misure del software 51 Luca Mainetti

Shared good practice
! Check before check-in
– Programmers are responsible for organizing their own code reviews
with other team members before the code is checked in to the build
system.
! Never break the build
– Team members should not check in code that causes the system to
fail. Developers have to test their code changes against the whole
system and be confident that these work as expected.
! Fix problems when you see them
– If a programmer discovers problems or obscurities in code
developed by someone else, they can fix these directly rather than
referring them back to the original developer.
Gestione qualità e misure del software 52 Luca Mainetti

Reviews and agile methods
! The review process in agile software development is usually
informal.
! In Scrum, there is a review meeting after each iteration of
the software has been completed (a sprint review), where
quality issues and problems may be discussed.
! In Extreme Programming, pair programming ensures that
code is constantly being examined and reviewed by another
team member.
Gestione qualità e misure del software 53 Luca Mainetti

Pair programming
! This is an approach where 2 people are responsible for
code development and work together to achieve this.
! Code developed by an individual is therefore constantly
being examined and reviewed by another team member.
! Pair programming leads to a deep knowledge of a program,
as both programmers have to understand the program in
detail to continue development.
! This depth of knowledge is difficult to achieve in inspection
processes and pair programming can find bugs that would
not be discovered in formal inspections.
Gestione qualità e misure del software 54 Luca Mainetti

Pair programming weaknesses
! Mutual misunderstandings
– Both members of a pair may make the same mistake in
understanding the system requirements. Discussions may reinforce
these errors.
! Pair reputation
– Pairs may be reluctant to look for errors because they do not want to
slow down the progress of the project.
! Working relationships
– The pair’s ability to discover defects is likely to be compromised by
their close working relationship that often leads to reluctance to
criticize work partners.
Gestione qualità e misure del software 55 Luca Mainetti

Agile QM and large systems
! When a large system is being developed for an external
customer, agile approaches to quality management with
minimal documentation may be impractical.
– If the customer is a large company, it may have its own quality
management processes and may expect the software development
company to report on progress in a way that is compatible with
them.
– Where there are several geographically distributed teams involved in
development, perhaps from different companies, then informal
communications may be impractical.
– For long-lifetime systems, the team involved in development will
change without documentation, new team members may find it
impossible to understand development.
Gestione qualità e misure del software 56 Luca Mainetti

Software measurement
Gestione qualità e misure del software Luca Mainetti

Software measurement
! Software measurement is concerned with deriving a
numeric value for an attribute of a software product or
process.
! This allows for objective comparisons between techniques
and processes.
! Although some companies have introduced measurement
programmes, most organisations still don’t make systematic
use of software measurement.
! There are few established standards in this area.
Gestione qualità e misure del software 58 Luca Mainetti

Software metric
! Any type of measurement which relates to a software
system, process or related documentation
– Lines of code in a program, the Fog index, number of person-days
required to develop a component.
! Allow the software and the software process to be
quantified.
! May be used to predict product attributes or to control the
software process.
! Product metrics can be used for general predictions or to
identify anomalous components.
Gestione qualità e misure del software 59 Luca Mainetti

Types of process metric
! The time taken for a particular process to be completed
– This can be the total time devoted to the process, calendar time, the
time spent on the process by particular engineers, and so on.
! The resources required for a particular process
– Resources might include total effort in person-days, travel costs or
computer resources.
! The number of occurrences of a particular event
– Examples of events that might be monitored include the number of
defects discovered during code inspection, the number of
requirements changes requested, the number of bug reports in a
delivered system and the average number of lines of code modified
in response to a requirements change.
Gestione qualità e misure del software 60 Luca Mainetti

Predictor and control measurements
Software Software
process product
Control metric Predictor metric
measurements measurements
Management
decisions
Gestione qualità e misure del software 61 Luca Mainetti

Use of measurements
! To assign a value to system quality attributes
– By measuring the characteristics of system components, such as
their cyclomatic complexity, and then aggregating these
measurements, you can assess system quality attributes, such as
maintainability.
! To identify the system components whose quality is sub-
standard
– Measurements can identify individual components with
characteristics that deviate from the norm. For example, you can
measure components to discover those with the highest complexity.
These are most likely to contain bugs because the complexity
makes them harder to understand.
Gestione qualità e misure del software 62 Luca Mainetti

Metrics assumptions
! A software property can be measured accurately.
! The relationship exists between what we can
measure and what we want to know. We can only measure
internal attributes but are often more interested in external
software attributes.
! This relationship has been formalised and validated.
! It may be difficult to relate what can be measured to
desirable external quality attributes.
Gestione qualità e misure del software 63 Luca Mainetti

Relationships between internal and external
software
External quality attributes Internal attributes
Depth of inheritance tree
Maintainability
Cyclomatic complexity
Reliability
Program size in lines
of code
Reusability
Number of error
messages
Usability
Length of user manual
Gestione qualità e misure del software 64 Luca Mainetti

Problems with measurement in industry
! It is impossible to quantify the return on investment of introducing
an organizational metrics program.
! There are no standards for software metrics or standardized
processes for measurement and analysis.
! In many companies, software processes are not standardized
and are poorly defined and controlled.
! Most work on software measurement has focused on code-based
metrics and plan-driven development processes. However, more
and more software is now developed by configuring ERP
systems or COTS (Commercial Off-the-Shelf).
! Introducing measurement adds additional overhead to processes.
Gestione qualità e misure del software 65 Luca Mainetti

Empirical software engineering
! Software measurement and metrics are the basis of
empirical software engineering.
! This is a research area in which experiments on software
systems and the collection of data about real projects has
been used to form and validate hypotheses about software
engineering methods and techniques.
! Research on empirical software engineering, this has not
had a significant impact on software engineering practice.
! It is difficult to relate generic research to a project that is
different from the research study.
Gestione qualità e misure del software 66 Luca Mainetti

Product metrics
! A quality metric should be a predictor of product quality.
! Classes of product metric
– Dynamic metrics which are collected by measurements made of a
program in execution;
– Static metrics which are collected by measurements made of the
system representations;
– Dynamic metrics help assess efficiency and reliability
– Static metrics help assess complexity, understandability and
maintainability.
Gestione qualità e misure del software 67 Luca Mainetti

Dynamic and static metrics
! Dynamic metrics are closely related to software quality
attributes
– It is relatively easy to measure the response time of a system
(performance attribute) or the number of failures (reliability attribute).
! Static metrics have an indirect relationship with quality
attributes
– You need to try and derive a relationship between these metrics and
properties such as complexity, understandability and maintainability.
Gestione qualità e misure del software 68 Luca Mainetti

Static software product metrics
| Software | metric | Description |     |     |     |     |     |     |     |
| -------- | ------ | ----------- | --- | --- | --- | --- | --- | --- | --- |
Fan-in/Fan-out Fan-in is a measure of the number of functions or methods that call
|     |     | another | function | or method | (say X). | Fan-out | is the | number | of  |
| --- | --- | ------- | -------- | --------- | -------- | ------- | ------ | ------ | --- |
functions that are called by function X. A high value for fan-in
means that X is tightly coupled to the rest of the design and
changes to X will have extensive knock-on effects. A high value for
fan-out suggests that the overall complexity of X may be high
because of the complexity of the control logic needed to coordinate
|     |     | the called | components. |     |     |     |     |     |     |
| --- | --- | ---------- | ----------- | --- | --- | --- | --- | --- | --- |
Length of code This is a measure of the size of a program. Generally, the larger
the size of the code of a component, the more complex and error-
prone that component is likely to be. Length of code has been
shown to be one of the most reliable metrics for predicting error-
|                                        |     | proneness | in components. |     |     |     |               |     |     |
| -------------------------------------- | --- | --------- | -------------- | --- | --- | --- | ------------- | --- | --- |
| Gestione qualità e misure del software |     |           |                | 69  |     |     | Luca Mainetti |     |     |

Static software product metrics
| Software | metric | Description |     |     |     |     |
| -------- | ------ | ----------- | --- | --- | --- | --- |
Cyclomatic complexity This is a measure of the control complexity of a program. This
control complexity may be related to program understandability. I
|     |     | discuss | cyclomatic | complexity | in Chapter | 8.  |
| --- | --- | ------- | ---------- | ---------- | ---------- | --- |
Length of identifiers This is a measure of the average length of identifiers (names for
variables, classes, methods, etc.) in a program. The longer the
identifiers, the more likely they are to be meaningful and hence the
|     |     | more | understandable | the | program. |     |
| --- | --- | ---- | -------------- | --- | -------- | --- |
Depth of conditional  This is a measure of the depth of nesting of if-statements in a
nesting program. Deeply nested if-statements are hard to understand and
|     |     | potentially | error-prone. |     |     |     |
| --- | --- | ----------- | ------------ | --- | --- | --- |
Fog index This is a measure of the average length of words and sentences in
documents. The higher the value of a document’s Fog index, the
|                                        |     | more | difficult the | document | is to understand. |               |
| -------------------------------------- | --- | ---- | ------------- | -------- | ----------------- | ------------- |
| Gestione qualità e misure del software |     |      |               | 70       |                   | Luca Mainetti |

The CK object-oriented metrics suite
Object-oriented Description
metric
Weighted methods This is the number of methods in each class, weighted by the complexity of each
per class (WMC) method. Therefore, a simple method may have a complexity of 1, and a large and
complex method a much higher value. The larger the value for this metric, the more
complex the object class. Complex objects are more likely to be difficult to
understand. They may not be logically cohesive, so cannot be reused effectively as
superclasses in an inheritance tree.
Depth of inheritance This represents the number of discrete levels in the inheritance tree where
tree (DIT) subclasses inherit attributes and operations (methods) from superclasses. The
deeper the inheritance tree, the more complex the design. Many object classes may
have to be understood to understand the object classes at the leaves of the tree.
Number of children This is a measure of the number of immediate subclasses in a class. It measures the
(NOC) breadth of a class hierarchy, whereas DIT measures its depth. A high value for NOC
may indicate greater reuse. It may mean that more effort should be made in
validating base classes because of the number of subclasses that depend on them.
Gestione qualità e misure del software 71 Luca Mainetti

The CK object-oriented metrics suite
| Object-oriented | Description |     |     |     |     |     |     |
| --------------- | ----------- | --- | --- | --- | --- | --- | --- |
metric
Coupling between  Classes are coupled when methods in one class use methods or instance variables
object classes (CBO) defined in a different class. CBO is a measure of how much coupling exists. A high
value for CBO means that classes are highly dependent, and therefore it is more
|     | likely that | changing | one class | will affect | other classes | in the | program. |
| --- | ----------- | -------- | --------- | ----------- | ------------- | ------ | -------- |
Response for a class  RFC is a measure of the number of methods that could potentially be executed in
(RFC) response to a message received by an object of that class. Again, RFC is related to
complexity. The higher the value for RFC, the more complex a class and hence the
|     | more likely | it is that | it will | include errors. |     |     |     |
| --- | ----------- | ---------- | ------- | --------------- | --- | --- | --- |
Lack of cohesion in  LCOM is calculated by considering pairs of methods in a class. LCOM is the
methods (LCOM) difference between the number of method pairs without shared attributes and the
number of method pairs with shared attributes. The value of this metric has been
widely debated and it exists in several variations. It is not clear if it really adds any
additional, useful information over and above that provided by other metrics.
| Gestione qualità e misure del software |     |     |     | 72  |     |     | Luca Mainetti |
| -------------------------------------- | --- | --- | --- | --- | --- | --- | ------------- |

McCabes Metric: Cyclomatic Complexity
! Set of independent paths through the graph (basis set)
! V(G) = E – N + 2
– E is the number of flow graph edges
– N is the number of nodes
! V(G) = P + 1
– P is the number of predicate nodes
Gestione qualità e misure del software 73 Luca Mainetti

Example 1
int arr[] = {1, 7, 4, 9, 12, 7, -1, 13};
int arrSize = 8;
int min = arr[0];
for(int i = 0; i < arrSize; i++){
if( arr[i] < min){
min = arr[i];
}
}
System.out.println("Array minimum = " + min);
Gestione qualità e misure del software 74 Luca Mainetti

Computing V(G) for example 1
! V(G) = 11 – 10 + 2 = 3
! V(G) = 2 + 1 = 3
| Gestione qualità e misure del software | 75  | Luca Mainetti |
| -------------------------------------- | --- | ------------- |

Example 2
i = 0; n = 4;
while (i<n-1) do
j = i + 1;
while (j<n) do
if A[i]<A[j] then
swap(A[i], A[j]);
end do;
j = j+1;
end do;
Gestione qualità e misure del software 76 Luca Mainetti

Flow Graph for example 2
1
2
3
|     | 7   | 4   |     | 5   |     |
| --- | --- | --- | --- | --- | --- |
6
| Gestione qualità e misure del software |     |     | 77  |     | Luca Mainetti |
| -------------------------------------- | --- | --- | --- | --- | ------------- |

Computing V(G) for example 2
! V(G) = 9 – 7 + 2 = 4
! V(G) = 3 + 1 = 4
! Basis Set
– 1, 7
– 1, 2, 6, 1, 7
– 1, 2, 3, 4, 5, 2, 6, 1, 7
– 1, 2, 3, 5, 2, 6, 1, 7
Gestione qualità e misure del software 78 Luca Mainetti

Meaning
! V(G) is the number of (enclosed) regions/areas of the
planar graph
! Number of regions increases with the number of decision
paths and loops
! A quantitative measure of testing difficulty and an indication
of ultimate reliability
! Experimental data shows value of V(G) should be no more
then 10 - testing is very difficulty above this value
! Smaller the V(G) the simpler the module
! A high cyclomatic complexity indicates that the code may be
of low quality and difficult to test and maintain
Gestione qualità e misure del software 79 Luca Mainetti

Software component analysis
! System component can be analyzed separately using a
range of metrics.
! The values of these metrics may then compared for
different components and, perhaps, with historical
measurement data collected on previous projects.
! Anomalous measurements, which deviate significantly from
the norm, may imply that there are problems with the quality
of these components.
Gestione qualità e misure del software 80 Luca Mainetti

The process of product measurement
Choose Analyze
measurements anomalous
to be made components
Select Identify
components to anomalous
be assessed measurements
Measure
component
characteristics
Gestione qualità e misure del software 81 Luca Mainetti

Measurement ambiguity
! When you collect quantitative data about software and
software processes, you have to analyze that data to
understand its meaning.
! It is easy to misinterpret data and to make inferences that
are incorrect.
! You cannot simply look at the data on its own. You must
also consider the context where the data is collected.
Gestione qualità e misure del software 82 Luca Mainetti

Measurement surprises
! Reducing the number of faults in a program leads to an
increased number of help desk calls
– The program is now thought of as more reliable and so has a wider
more diverse market. The percentage of users who call the help
desk may have decreased but the total may increase;
– A more reliable system is used in a different way from a system
where users work around the faults. This leads to more help desk
calls.
Gestione qualità e misure del software 83 Luca Mainetti

Software context
! Processes and products that are being measured are not
insulated from their environment.
! The business environment is constantly changing and it is
impossible to avoid changes to work practice just because
they may make comparisons of data invalid.
! Data about human activities cannot always be taken at face
value. The reasons why a measured value changes are
often ambiguous. These reasons must be investigated in
detail before drawing conclusions from any measurements
that have been made.
Gestione qualità e misure del software 84 Luca Mainetti

Software analytics
! Software analytics is analytics on software data for
managers and software engineers with the aim of
empowering software development individuals and teams to
gain and share insight from their data to make better
decisions.
Gestione qualità e misure del software 85 Luca Mainetti

Software analytics enablers
! The automated collection of user data by software product
companies when their product is used.
– If the software fails, information about the failure and the state of the
system can be sent over the Internet from the user’s computer to
servers run by the product developer.
! The use of open source software available on platforms
such as Sourceforge and GitHub and open source
repositories of software engineering data.
– The source code of open source software is available for automated
analysis and this can sometimes be linked with data in the open
source repository.
Gestione qualità e misure del software 86 Luca Mainetti

Analytics tool use
! Tools should be easy to use as managers are unlikely to
have experience with analysis.
! Tools should run quickly and produce concise outputs
rather than large volumes of information.
! Tools should make many measurements using as many
parameters as possible. It is impossible to predict in
advance what insights might emerge.
! Tools should be interactive and allow managers and
developers to explore the analyses.
Gestione qualità e misure del software 87 Luca Mainetti

Status of software analytics
! Software analytics is still immature and it is too early to say
what effect it will have.
! Not only are there general problems of ‘big data’
processing, our knowledge depends on collected data from
large companies.
– This is primarily from software products and it is unclear if the tools
and techniques that are appropriate for products can also be used
with custom software.
! Small companies are unlikely to invest in the data collection
systems that are required for automated analysis so may
not be able to use software analytics.
Gestione qualità e misure del software 88 Luca Mainetti

Key points
! Software quality management is concerned with ensuring
that software has a low number of defects and that it
reaches the required standards of maintainability, reliability,
portability etc. Software standards are important for quality
assurance as they represent an identification of ‘best
practice’. When developing software, standards provide a
solid foundation for building good quality software.
! Reviews of the software process deliverables involve a
team of people who check that quality standards are being
followed. Reviews are the most widely used technique for
assessing quality.
Gestione qualità e misure del software 89 Luca Mainetti

Key points
! In a program inspection or peer review, a small team
systematically checks the code. They read the code in detail
and look for possible errors and omissions. The problems
detected are discussed at a code review meeting.
! Agile quality management relies on establishing a quality
culture where the development team works together to
improve software quality.
! Software measurement can be used to gather quantitative
data about software and the software process.
Gestione qualità e misure del software 90 Luca Mainetti

Key points
! You may be able to use the values of the software metrics
that are collected to make inferences about product and
process quality.
! Product quality metrics are particularly useful for
highlighting anomalous components that may have quality
problems. These components should then be analyzed in
more detail.
! Software analytics is the automated analysis of large
volumes of software product and process data to discover
relationships that may provide insights for project managers
and developers.
Gestione qualità e misure del software 91 Luca Mainetti

| Tecniche | di stima | dei | costi | del  |
| -------- | -------- | --- | ----- | ---- |
software
Gestione qualità e misure del software Luca Mainetti

Covered topics
! Halstead size oriented metric
! COCOMO cost modeling
| Gestione qualità e misure del software | 93  | Luca Mainetti |
| -------------------------------------- | --- | ------------- |

Halstead Metric
Gestione qualità e misure del software Luca Mainetti

Size oriented metric: Halstead Software Science
! Primitive measures
– n : number of unique operators
1
– n : number of unique operands
2
– N : total number of operators
1
– N : total number of operands
2
! Used to derive
– Maintenance effort of software
– Testing time required for software
Gestione qualità e misure del software 95 Luca Mainetti

Example program
public static void sort(int x []) {
for (int i=0; i < x.length-1; i++) {
for (int j=i+1; j < x.length; j++) {
if (x[i] > x[j]) {
int save=x[i]; operator, 1 occurrence
x[i]=x[j]; x[j]=save
}
}
}
}
operator, 2 occurrences
Gestione qualità e misure del software 96 Luca Mainetti

operator                     # of occurrences
| public   | 1      |     |
| -------- | ------ | --- |
| sort()   | 1      |     |
| int      | 4      |     |
| []       | 7      |     |
| {}       | 4      |     |
| for {;;} | 2      |     |
| if ()    | 1      |     |
| =        | 5      |     |
| <        | 2      |     |
| …        | …      |     |
| n = 17   | N = 39 |     |
1 1
| Gestione qualità e misure del software | 97  | Luca Mainetti |
| -------------------------------------- | --- | ------------- |

Example program
public static void sort(int x []) {
for (int i=0; i < x.length-1; i++) {
for (int j=i+1; j < x.length; j++) {
if (x[i] > x[j]) {
int save=x[i];
x[i]=x[j]; x[j]=save
}
}
operand, 2 occurrences
}
operand, 2 occurrences
}
Gestione qualità e misure del software 98 Luca Mainetti

operand                     # of occurrences
| x      | 9      |     |
| ------ | ------ | --- |
| length | 2      |     |
| i      | 7      |     |
| j      | 6      |     |
| save   | 2      |     |
| 0      | 1      |     |
| 1      | 2      |     |
| n = 7  | N = 29 |     |
2 2
| Gestione qualità e misure del software | 99  | Luca Mainetti |
| -------------------------------------- | --- | ------------- |

Halstead’s metrics
| ! Size of vocabulary: n |         | = n | + n |     |     |     |
| ----------------------- | ------- | --- | --- | --- | --- | --- |
|                         |         |     | 1 2 |     |     |     |
| ! Program length: N     |         | = N | + N |     |     |     |
|                         |         | 1   | 2   |     |     |     |
| ! Volume: V             | = N log | n   |     |     |     |     |
2
| Level of abstraction: L |     | = V*/ V |     |     |     |     |
| ----------------------- | --- | ------- | --- | --- | --- | --- |
!
V* = volume of most compact form of a program
For sort(x[]), V* = 2 log 2
| Approximation: L’                      |           | = (2/n | )(n /N    | )           |         |               |
| -------------------------------------- | --------- | ------ | --------- | ----------- | ------- | ------------- |
|                                        |           |        | 1 2       | 2           |         |               |
| ! Programming effort: E                |           | = V/L  |           |             |         |               |
| ! Estimated programming time: T ’      |           |        |           | = E/18      |         |               |
| ! Estimate of N: N ’                   |           | = n    | log n + n | log n       |         |               |
|                                        |           | 1      | 2 1       | 2 2 2       |         |               |
|                                        | = 68, N ’ |        |           | = 0.015, L’ |         |               |
| ! For sort(x[]): N                     |           |        | = 89, L   |             | = 0.028 |               |
| ! Number of delivered bugs: B          |           |        | = V/3000  |             |         |               |
| Gestione qualità e misure del software |           |        |           | 100         |         | Luca Mainetti |

COCOMO cost modeling
by Ian Sommerville
Creative Commons License, Attribution 2.5
UK:Scotland
© Ian Sommerville 2018

Generic formula for effort
PM = c x KLOCk
Legend
• PM: person month
• KLOC: K lines of code
• c, k depend on the model
• k>1 (non-linear growth)
Initial estimate then calibrated using a number
of "cost drivers"
Gestione qualità e misure del software 102 Luca Mainetti

COCOMO cost modeling
! An empirical model based on project experience.
! Well-documented, ‘independent’ model which is not tied to a
specific software vendor.
! Long history from initial version published in 1981
(COCOMO-81) through various instantiations to COCOMO
2.
! COCOMO 2 takes into account different approaches to
software development, reuse, etc.
Gestione qualità e misure del software 103 Luca Mainetti

COCOMO 2 models
! COCOMO 2 incorporates a range of sub-models that
produce increasingly detailed software estimates.
! The sub-models in COCOMO 2 are:
– Application composition model. Used when software is composed
from existing parts.
– Early design model. Used when requirements are available but
design has not yet started.
– Reuse model. Used to compute the effort of integrating reusable
components.
– Post-architecture model. Used once the system architecture has
been designed and more information about the system is available.
Gestione qualità e misure del software 104 Luca Mainetti

COCOMO estimation models
Systems developed
|     |           | Based on |             | Used for |               |
| --- | --------- | -------- | ----------- | -------- | ------------- |
|     | Number of |          | Application |          | using dynamic |
composition model
|     | application points |     |     |     | languages, DB |
| --- | ------------------ | --- | --- | --- | ------------- |
programming etc.
Initial effort
Based on
|     | Number of function |     |     | Used for |     |
| --- | ------------------ | --- | --- | -------- | --- |
estimation based on
Early design model
points
system requirements
and design options
Effort to integrate
|     | Number of lines of | Based on |     | Used for |                     |
| --- | ------------------ | -------- | --- | -------- | ------------------- |
|     | code reused or     |          |     |          | reusable components |
Reuse model
|     | generated |     |     |     | or automatically |
| --- | --------- | --- | --- | --- | ---------------- |
generated code
|     |     |     |     | Used for | Development effort |
| --- | --- | --- | --- | -------- | ------------------ |
Based on
|     | Number of lines of |     | Post-architecture |     |     |
| --- | ------------------ | --- | ----------------- | --- | --- |
based on system
|     | source code |     | model |     |     |
| --- | ----------- | --- | ----- | --- | --- |
design specification
| Gestione qualità e misure del software |     |     | 105 |     | Luca Mainetti |
| -------------------------------------- | --- | --- | --- | --- | ------------- |

Application composition model
! Supports prototyping projects and projects where there is
extensive reuse.
Based on standard estimates of developer productivity in
!
application (object) points/month.
! Takes software tool use into account.
! Formula is
| –   | PM = | (NAP | x (1 | - %reuse | / 100 | )) / PROD |     |
| --- | ---- | ---- | ---- | -------- | ----- | --------- | --- |
– PM is the effort in person-months, NAP is the number of application
|                                        | points | and | PROD | is the | productivity. |     |               |
| -------------------------------------- | ------ | --- | ---- | ------ | ------------- | --- | ------------- |
| Gestione qualità e misure del software |        |     |      |        | 106           |     | Luca Mainetti |

Application points
! Alternative to function points, named also as «object points»
(Banker, Kauffman et al. 1994).
! NAP = a weighted estimate of:
– The number of separate screens that are displayed. Simple screens
count as 1 object point, moderately complex screens count as 2 and
very complex screens count as 3 object points.
– The number of reports that are produced. For simple reports, count 2
object points, for moderately complex reports, count 5 and for
reports which are likely to be difficult to produce, count 8 object
points.
– The number of modules in imperative programming languages such
as Java or C++ that must be developed to supplement the database
programming code. Each of these modules counts as 10 object
points.
Gestione qualità e misure del software 107 Luca Mainetti

Application-point productivity
| Developer’s  | Very low | Low | Nominal | High | Very high |
| ------------ | -------- | --- | ------- | ---- | --------- |
experience
and capability
| ICASE maturity  | Very low | Low | Nominal | High | Very high |
| --------------- | -------- | --- | ------- | ---- | --------- |
and capability
| PROD  | 4   | 7   | 13  | 25  | 50  |
| ----- | --- | --- | --- | --- | --- |
(NAP/month)
| Gestione qualità e misure del software |     |     | 108 |     | Luca Mainetti |
| -------------------------------------- | --- | --- | --- | --- | ------------- |

Early design model
! Estimates can be made after the requirements have been
agreed.
! Based on a standard formula for algorithmic models
| !   | PM =   | A      | x SizeB    | x M          | where  |     |      |        |        |         |     |     |
| --- | ------ | ------ | ---------- | ------------ | ------ | --- | ---- | ------ | ------ | ------- | --- | --- |
|     | – M    | = PERS | x          | RCPX         | x RUSE | x   | PDIF | x PREX | x FCIL | x SCED; |     |     |
|     | – A    | = 2.94 | in initial | calibration; |        |     |      |        |        |         |     |     |
|     | – Size | in     | KLOC;      |              |        |     |      |        |        |         |     |     |
– B varies from 1.1 to 1.24 depending on novelty of the project,
|                                        | development |     |           | flexibility, |     | risk | management |     | approaches |               | and | the |
| -------------------------------------- | ----------- | --- | --------- | ------------ | --- | ---- | ---------- | --- | ---------- | ------------- | --- | --- |
|                                        | process     |     | maturity. |              |     |      |            |     |            |               |     |     |
| Gestione qualità e misure del software |             |     |           |              |     | 109  |            |     |            | Luca Mainetti |     |     |

Multipliers
! Multipliers reflect the capability of the developers, the non-
functional requirements, the familiarity with the development
platform, etc.
– RCPX - product reliability and complexity;
– RUSE - the reuse required;
– PDIF - platform difficulty;
– PREX - personnel experience;
– PERS - personnel capability;
– SCED - required schedule;
– FCIL - the team support facilities.
Gestione qualità e misure del software 110 Luca Mainetti

The reuse model
! Takes into account black-box code that is reused without
change and code that has to be adapted to integrate it with
new code.
! There are two versions:
– Black-box reuse where code is not modified. An effort estimate (PM)
is computed.
– White-box reuse where code is modified. A size estimate equivalent
to the number of lines of new source code is computed. This then
adjusts the size estimate for new code.
Gestione qualità e misure del software 111 Luca Mainetti

Reuse model estimates 1
! For generated code:
! PM = (ASLOC x AT / 100) / ATPROD
– ASLOC is the number of lines of generated code
– AT is the percentage of code automatically generated.
– ATPROD is the productivity of engineers in integrating this code.
Gestione qualità e misure del software 112 Luca Mainetti

Reuse model estimates 2
! When code has to be understood and integrated:
| ! ESLOC = ASLOC x (1 - AT / 100) x AAM. |     |     |
| --------------------------------------- | --- | --- |
– ASLOC and AT as before.
– AAM is the adaptation adjustment multiplier computed from the
costs of changing the reused code, the costs of understanding how
to integrate the code and the costs of reuse decision making.
| Gestione qualità e misure del software | 113 | Luca Mainetti |
| -------------------------------------- | --- | ------------- |

Post-architecture level
! Uses the same formula as the early design model but with
17 rather than 7 associated multipliers.
! The code size is estimated as:
– Number of lines of new code to be developed;
– Estimate of equivalent number of lines of new code computed using
the reuse model;
– An estimate of the number of lines of code that have to be modified
according to requirements changes.
Gestione qualità e misure del software 114 Luca Mainetti

The exponent term
! This depends on 5 scale factors (see next slide). Their
sum/100 is added to 1.01
! A company takes on a project in a new domain. The client
has not defined the process to be used and has not allowed
time for risk analysis. The company has a CMM level 2
rating.
| – Precedenteness - | new project (4) |     |     |     |
| ------------------ | --------------- | --- | --- | --- |
– Development flexibility - no client involvement - Very high (1)
– Architecture/risk resolution - No risk analysis - V. Low .(5)
| – Team cohesion -    | new team -     | nominal (3) |             |     |
| -------------------- | -------------- | ----------- | ----------- | --- |
| – Process maturity - | some control - |             | nominal (3) |     |
! Scale factor is therefore 1.17.
| Gestione qualità e misure del software |     | 115 |     | Luca Mainetti |
| -------------------------------------- | --- | --- | --- | ------------- |

Scale factors used in the exponent computation
in the post-architecture model
| Scale factor | Explanation |     |     |     |     |     |     |     |     |     |     |     |
| ------------ | ----------- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- |
Architecture/risk resolution Reflects the extent of risk analysis carried out. Very low means little
|     | analysis; | extra-high |     |     | means | a   | complete | and thorough |     | risk | analysis. |     |
| --- | --------- | ---------- | --- | --- | ----- | --- | -------- | ------------ | --- | ---- | --------- | --- |
Development flexibility Reflects the degree of flexibility in the development process. Very low
means a prescribed process is used; extra-high means that the client
|     | sets only | general |     | goals. |     |     |     |     |     |     |     |     |
| --- | --------- | ------- | --- | ------ | --- | --- | --- | --- | --- | --- | --- | --- |
Precedentedness Reflects the previous experience of the organization with this type of
project. Very low means no previous experience; extra-high means that
|     | the organization |     |     | is completely |     |     | familiar | with this | application |     | domain. |     |
| --- | ---------------- | --- | --- | ------------- | --- | --- | -------- | --------- | ----------- | --- | ------- | --- |
Process maturity Reflects the process maturity of the organization. The computation of
|     | this value |     | depends |     | on  | the | CMM | Maturity | Questionnaire, |     |     | but an |
| --- | ---------- | --- | ------- | --- | --- | --- | --- | -------- | -------------- | --- | --- | ------ |
estimate can be achieved by subtracting the CMM process maturity
|     | level from | 5.  |     |     |     |     |     |     |     |     |     |     |
| --- | ---------- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- |
Team cohesion Reflects how well the development team knows each other and work
together. Very low means very difficult interactions; extra-high means
|                                        | an integrated |     | and | effective |     | team | with | no communication |     |               | problems. |     |
| -------------------------------------- | ------------- | --- | --- | --------- | --- | ---- | ---- | ---------------- | --- | ------------- | --------- | --- |
| Gestione qualità e misure del software |               |     |     | 116       |     |      |      |                  |     | Luca Mainetti |           |     |

Multipliers
! Product attributes
–
Concerned with required characteristics of the software product
being developed.
| ! Computer |     | attributes |     |     |     |     |
| ---------- | --- | ---------- | --- | --- | --- | --- |
– Constraints imposed on the software by the hardware platform.
| ! Personnel |     | attributes |     |     |     |     |
| ----------- | --- | ---------- | --- | --- | --- | --- |
– Multipliers that take the experience and capabilities of the people
|           | working    | on the | project | into | account. |     |
| --------- | ---------- | ------ | ------- | ---- | -------- | --- |
| ! Project | attributes |        |         |      |          |     |
–
Concerned with the particular characteristics of the software
|                                        | development |     | project. |     |     |               |
| -------------------------------------- | ----------- | --- | -------- | --- | --- | ------------- |
| Gestione qualità e misure del software |             |     |          |     | 117 | Luca Mainetti |

The effect of cost drivers on effort estimates
|     | Exponent value          | 1.17    |     |     |     |
| --- | ----------------------- | ------- | --- | --- | --- |
|     | System size (including  | 128,000 | DSI |     |     |
factors for reuse and
requirements volatility)
|     | Initial COCOMO estimate  | 730 person-months |     |     |     |
| --- | ------------------------ | ----------------- | --- | --- | --- |
without cost drivers
|     | Reliability       | Very high,      | multiplier    | = 1.39 |     |
| --- | ----------------- | --------------- | ------------- | ------ | --- |
|     | Complexity        | Very high,      | multiplier    | = 1.3  |     |
|     | Memory constraint | High,           | multiplier =  | 1.21   |     |
|     | Tool use          | Low, multiplier | = 1.12        |        |     |
|     | Schedule          | Accelerated,    | multiplier    | = 1.29 |     |
|     | Adjusted COCOMO   | 2,306           | person-months |        |     |
estimate
| Gestione qualità e misure del software |     | 118 |     |     | Luca Mainetti |
| -------------------------------------- | --- | --- | --- | --- | ------------- |

The effect of cost drivers on effort estimates
|     | Exponent value    | 1.17              |            |        |     |
| --- | ----------------- | ----------------- | ---------- | ------ | --- |
|     | Reliability       | Very low,         | multiplier | = 0.75 |     |
|     | Complexity        | Very low,         | multiplier | = 0.75 |     |
|     | Memory constraint | None,             | multiplier | = 1    |     |
|     | Tool use          | Very high,        | multiplier | = 0.72 |     |
|     | Schedule          | Normal,           | multiplier | = 1    |     |
|     | Adjusted COCOMO   | 295 person-months |            |        |     |
estimate
| Gestione qualità e misure del software |     | 119 |     |     | Luca Mainetti |
| -------------------------------------- | --- | --- | --- | --- | ------------- |

Project duration and staffing
! As well as effort estimation, managers must estimate the
calendar time required to complete a project and when staff
will be required.
! Calendar time can be estimated using a COCOMO 2
formula
– TDEV = 3 x (PM)(0.33 + 0.2 x (B - 1.01))
– PM is the effort computation and B is the exponent computed as
discussed above (B is 1 for the early prototyping model). This
computation predicts the nominal schedule for the project.
! The time required is independent of the number of people
working on the project.
Gestione qualità e misure del software 120 Luca Mainetti

Staffing requirements
! Staff required can’t be computed by diving the development
time by the required schedule.
! The number of people working on a project varies
depending on the phase of the project.
! The more people who work on the project, the more total
effort is usually required.
! A very rapid build-up of people often correlates with
schedule slippage.
Gestione qualità e misure del software 121 Luca Mainetti