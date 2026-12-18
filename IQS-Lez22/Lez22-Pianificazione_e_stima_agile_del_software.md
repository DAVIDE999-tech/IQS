Ingegneria del Software e Qualità del Software
a.a. 2026-2027
Pianificazione e stima agile del software
Prof. Luca Mainetti
Università del Salento

Covered topics
! Function Points
! Data Flow Diagrams
! Agile estimation techniques
| Pianificazione e stima agile | 2   | Luca Mainetti |
| ---------------------------- | --- | ------------- |

Function Points
Pianificazione e stima agile Luca Mainetti

Function points
! A productivity measure, empirically justified
! Motivation: define and measure the amount of value (or
functionality) produced per unit time
! Principle: determine complexity of an application as its
function point
Pianificazione e stima agile 4 Luca Mainetti

Function point definition
! A weighted sum of 5 characteristic factors
Item Weight
Number of inputs 4
Number of outputs 5
Number of inquiries 4
Number of files 10
Number of interfaces 7
Pianificazione e stima agile 5 Luca Mainetti

Function point model
| Pianificazione e stima agile | 6   | Luca Mainetti |
| ---------------------------- | --- | ------------- |

Analyzing the information domain
weighting factor
count simple  avg. complex
measurement parameter
number of user inputs
|     |     |                           |     |     | X  3  | 4  6  | =   |     |
| --- | --- | ------------------------- | --- | --- | ----- | ----- | --- | --- |
|     |     |                           |     |     |       |       |     |     |
|     |     | number of user outputs    |     |     | X  4  | 5  7  | =   |     |
|     |     |                           |     |     |       |       |     |     |
|     |     | number of user inquiries  |     |     | X  3  | 4  6  | =   |     |

|     |     |                          |     |     |       |         |     |     |
| --- | --- | ------------------------ | --- | --- | ----- | ------- | --- | --- |
|     |     | number of files          |     |     | X  7  | 10  15  | =   |     |
|     |     |                          |     |     |       |         |     |     |
|     |     | number of ext.interfaces |     |     | X 5   | 7 10    | =   |     |
count-total
complexity multiplier
function points
Assuming all inputs with the same weight, all output with the same weight, …
Complete Formula for the Unadjusted Function Points:
| å                            | Wi + å | Wo     | + å     | Win | + å           | Wif | + å                | Wei |
| ---------------------------- | ------ | ------ | ------- | --- | ------------- | --- | ------------------ | --- |
| Inputs                       |        | Output | Inquiry |     | InternalFiles |     | ExternalInterfaces |     |
| Pianificazione e stima agile |        |        |         | 7   |               |     | Luca Mainetti      |     |

Taking complexity into account
Factors are rated on a scale of 0 (not important)
to 5 (very important):
data communications on-line update
distributed functions complex processing
heavily used configuration installation ease
transaction rate operational ease
on-line data entry multiple sites
end user efficiency facilitate change
Formula:
å
CM = F
ComplexityMultiplier
ComplexityMultiplier
Pianificazione e stima agile 8 Luca Mainetti

Value Adjustment Factors
Adjusted FP:
AFP = UFP x (0.65 + 0.01 x VAF)
| Pianificazione e stima agile | 9   | Luca Mainetti |
| ---------------------------- | --- | ------------- |

An example of FP estimation
! We want to estimate the PF of a simple university system
! The system must enable students to fill their study plan
cards (KRS) online
! Moreover, the system enables students to check the
schedule of lectures, and check the courses value
Pianificazione e stima agile 10 Luca Mainetti

Steps for the estimation
! 1. Analyze functionalities through use cases
! 2. Design a domain model through a UML class diagram or
EER schema
! 3. (Optional) Analyze the information needs (Inputs,
Outputs, Inquiries) through an interface mockup
! 4. Design the system through a DFD
Pianificazione e stima agile 11 Luca Mainetti

Step 1: use cases
International Journal of Computer Applications (0975 – 8887)
Volume 70– No.10, May 2013
Table 3. CFP Calculation of Academic System based
Academic System
on Object Oriented Model
Filling The Study «uses»
Plan Card (KRS) Confirming The Study
Plan Card (KRS)
«extends»
Checking The
Courses Schedule
Updating The Study
Plan Card (KRS)
Students
Checking The
Courses Value
Then calculate its RCAF :
Fig 2: Use Case Diagram of Academic System
Table 4. RCAF Calculation of Academic System based
(cid:120) Class Diagram
on Object Oriented Model
Pianificazione e stima agile 12 Luca Mainetti
Then, the FP of academic system based on UML
modeling can be calculated :
FP = CFP x ( 0.65 + 0.01 x RCAF )
= 148 x ( 0.65 + 0.01 x 53 )
= 174.64
5.2 Structural Modeling
Fig 3: Class Diagram of Academic System
(cid:120) Entity Relationship Diagram
(cid:120) Function Point Calculation
Name
Gender Year of Academic Semester
Function Point (FP) calculation could be mapped into use-
Birth Date Room Code
case and class diagram which have built before through Address
Lecturer Name
the FP equation, and the results of the two diagrams can NIM Range of SKS
1 1
Student Filling KRS Time
be analyzed following :
Password
GPA GPA of Semester Courses Name
(cid:120) The number of input application = 7
N
N
Namely : login, logout, filling KRS, confirming KRS, M
Checking Values of
1
updating KRS, checking the courses schedule,
Courses Code Time
checking the courses value. 1 1
Courses Schedule
(cid:120) The number of output application = 5 Amount of SKS
Courses Name
Namely : KRS, subject, lecture schedule, lecturer,
Room Code Lecturer Name
classroom.
(cid:120) The number of online query = 7
Fig 4: ERD of Academic System
Namely : showing courses schedule, saving KRS,
updating KRS, showing courses value, showing
(cid:120) Data Flow Diagram
lecturers name, showing classroom, verify the
username and password (login).
(cid:120) The number of logic file = 5
Namely : lecturer, courses value, subject, classroom,
student.
(cid:120) The number of external interface = 0
3

International Journal of Computer Applications (0975 – 8887)
Volume 70– No.10, May 2013
Table 3. CFP Calculation of Academic System based
Academic System
on Object Oriented Model
|     |     | Filling The Study |     | «uses» |                      |     |     |     |     |     |     |     |     |     |     |     |
| --- | --- | ----------------- | --- | ------ | -------------------- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- |
|     |     | Plan Card (KRS)   |     |        | Confirming The Study |     |     |     |     |     |     |     |     |     |     |     |
Plan Card (KRS)
«extends»
Checking The
Courses Schedule
Updating The Study
Plan Card (KRS)
Students
Checking The
Courses Value

Then calculate its RCAF :
SFtieg 2p:  U2sea C:a sUe DMiaLgr admo ofm Acaadinem imc Soysdteme l
Table 4. RCAF Calculation of Academic System based
(cid:120)  Class Diagram
on Object Oriented Model

|     |     |     |     |     |     |     |     |     | Then,  | the  | FP  | of  academic  | system  | based  | on  | UML  |
| --- | --- | --- | --- | --- | --- | --- | --- | --- | ------ | ---- | --- | ------------- | ------- | ------ | --- | ---- |
modeling can be calculated :
FP = CFP x ( 0.65 + 0.01 x RCAF )
      = 148 x ( 0.65 + 0.01 x 53 )

      = 174.64
5.2  Structural Modeling
Fig 3: Class Diagram of Academic System
(cid:120)  Entity Relationship Diagram
| Pianificazione e stima agile |     |     | 13  |     |     |     |     | Luca Mainetti |     |     |     |     |     |     |     |     |
| ---------------------------- | --- | --- | --- | --- | --- | --- | --- | ------------- | --- | --- | --- | --- | --- | --- | --- | --- |
(cid:120)  Function Point Calculation
Name
Function Point (FP) calculation could be mapped into use- Gender Year of Academic Semester
|     |     |     |     |     |     |     |     |     | Birth Date |     |     |     |     |     | Room Code |     |
| --- | --- | --- | --- | --- | --- | --- | --- | --- | ---------- | --- | --- | --- | --- | --- | --------- | --- |
case  and  class  diagram  which  have  built  before  through  Address
Lecturer Name
Range of SKS
the FP equation, and the results of the two diagrams can  NIM
1
1
|     |     |     |     |     |     |     |     |     |     |     | Student |     | Filling | KRS |     | Time |
| --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | ------- | --- | ------- | --- | --- | ---- |
be analyzed following :
Password
|     |     |     |     |     |     |     |     |     |     |     |     | GPA | GPA of Semester |     | Courses Name |     |
| --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --------------- | --- | ------------ | --- |
(cid:120)  The number of input application = 7
N
N
|     | Namely : login, logout, filling KRS, confirming KRS,  |     |     |     |     |     |     |     |     |     |          | M   |           |     |     |     |
| --- | ----------------------------------------------------- | --- | --- | --- | --- | --- | --- | --- | --- | --- | -------- | --- | --------- | --- | --- | --- |
|     |                                                       |     |     |     |     |     |     |     |     |     | Checking |     | Values of |     |     |     |
1
|     | updating                     | KRS,  | checking  | the  | courses  |     | schedule,  |     |              |     |     |      |     |     |     |     |
| --- | ---------------------------- | ----- | --------- | ---- | -------- | --- | ---------- | --- | ------------ | --- | --- | ---- | --- | --- | --- | --- |
|     |                              |       |           |      |          |     |            |     | Courses Code |     |     | Time |     |     |     |     |
|     | checking the courses value.  |       |           |      |          |     |            |     |              |     | 1   | 1    |     |     |     |     |
Courses Schedule
(cid:120)  The number of output application = 5  Amount of SKS
Courses Name
|     | Namely  | :  KRS,  | subject,  | lecture  | schedule,  |     | lecturer,  |     |     |           |     |               |     |     |     |     |
| --- | ------- | -------- | --------- | -------- | ---------- | --- | ---------- | --- | --- | --------- | --- | ------------- | --- | --- | --- | --- |
|     |         |          |           |          |            |     |            |     |     | Room Code |     | Lecturer Name |     |     |     |     |
classroom.
(cid:120)  The number of online query = 7
Fig 4: ERD of Academic System
|     | Namely    | :  showing  | courses  | schedule,  |         | saving  |          | KRS,  |     |     |     |     |     |     |     |     |
| --- | --------- | ----------- | -------- | ---------- | ------- | ------- | -------- | ----- | --- | --- | --- | --- | --- | --- | --- | --- |
|     | updating  | KRS,        | showing  | courses    | value,  |         | showing  |       |     |     |     |     |     |     |     |     |
(cid:120)  Data Flow Diagram
|     | lecturers  | name,  | showing  | classroom,  |     | verify  |     | the  |     |     |     |     |     |     |     |     |
| --- | ---------- | ------ | -------- | ----------- | --- | ------- | --- | ---- | --- | --- | --- | --- | --- | --- | --- | --- |
username and password (login).

(cid:120)  The number of logic file = 5
Namely : lecturer, courses value, subject, classroom,
student.
(cid:120)
The number of external interface = 0

3

International Journal of Computer Applications (0975 – 8887)
Volume 70– No.10, May 2013
Table 3. CFP Calculation of Academic System based
Academic System
on Object Oriented Model
|     | Filling The Study |     | «uses» |                      |     |     |     |     |     |     |     |     |     |     |     |     |     |     |
| --- | ----------------- | --- | ------ | -------------------- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- |
|     | Plan Card (KRS)   |     |        | Confirming The Study |     |     |     |     |     |     |     |     |     |     |     |     |     |     |
Plan Card (KRS)
«extends»
Checking The
Courses Schedule
Updating The Study
Plan Card (KRS)
Students
Checking The
Courses Value

Then calculate its RCAF :
Fig 2: Use Case Diagram of Academic System
Table 4. RCAF Calculation of Academic System based
(cid:120)
Class Diagram
on Object Oriented Model

|     |     |     |     |     |     |     |     |     | Then,  | the  | FP  | of  | academic  |     | system  | based  | on  | UML  |
| --- | --- | --- | --- | --- | --- | --- | --- | --- | ------ | ---- | --- | --- | --------- | --- | ------- | ------ | --- | ---- |
modeling can be calculated :
FP = CFP x ( 0.65 + 0.01 x RCAF )
      = 148 x ( 0.65 + 0.01 x 53 )

      = 174.64
5.2  StruSctteupra 2l bM: oEdEeRlin dgo
|     |     |     |     |     |     |     |     |     |     |     |     |     |     |     | mani | model |     |     |
| --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | ---- | ----- | --- | --- |
Fig 3: Class Diagram of Academic System
(cid:120)  Entity Relationship Diagram
(cid:120)  Function Point Calculation
Name
|     |     |     |     |     |     |     |     |     |     |     |     | Gender |     |     | Year of Academic | Semester |     |     |
| --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | ------ | --- | --- | ---------------- | -------- | --- | --- |
Function Point (FP) calculation could be mapped into use-
|     |     |     |     |     |     |     |     |     | Birth Date |     |     |     |     |     |     |     | Room Code |     |
| --- | --- | --- | --- | --- | --- | --- | --- | --- | ---------- | --- | --- | --- | --- | --- | --- | --- | --------- | --- |
case  and  class  diagram  which  have  built  before  through  Address
Lecturer Name
Range of SKS
the FP equation, and the results of the two diagrams can  NIM
|     |     |     |     |     |     |     |     |     |     |     |         | 1   |     |         | 1   |     |     |      |
| --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | ------- | --- | --- | ------- | --- | --- | --- | ---- |
|     |     |     |     |     |     |     |     |     |     |     | Student |     |     | Filling |     | KRS |     | Time |
be analyzed following :
Password
|     |     |     |     |     |     |     |     |     |     |     |     |     | GPA | GPA of Semester |     |     | Courses Name |     |
| --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --------------- | --- | --- | ------------ | --- |
(cid:120)  The number of input application = 7
N N
M
Namely : login, logout, filling KRS, confirming KRS,  Checking Values of
1
| updating  | KRS,  | checking  | the  | courses  |     | schedule,  |     |     |              |     |     |     |      |     |     |     |     |     |
| --------- | ----- | --------- | ---- | -------- | --- | ---------- | --- | --- | ------------ | --- | --- | --- | ---- | --- | --- | --- | --- | --- |
|           |       |           |      |          |     |            |     |     | Courses Code |     |     |     | Time |     |     |     |     |     |
1 1
checking the courses value.
Courses Schedule
(cid:120)  The number of output application = 5  Amount of SKS
Courses Name
| Namely  | :  KRS,  | subject,  | lecture  | schedule,  |     | lecturer,  |     |     |     |           |     |               |     |     |     |     |     |     |
| ------- | -------- | --------- | -------- | ---------- | --- | ---------- | --- | --- | --- | --------- | --- | ------------- | --- | --- | --- | --- | --- | --- |
|         |          |           |          |            |     |            |     |     |     | Room Code |     | Lecturer Name |     |     |     |     |     |     |
classroom.
(cid:120)  The number of online query = 7
Fig 4: ERD of Academic System
| Namely    | :  showing  | courses  | schedule,  |         | saving  | KRS,     |     |     |     |     |     |     |     |     |     |     |     |     |
| --------- | ----------- | -------- | ---------- | ------- | ------- | -------- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- |
| updating  | KRS,        | showing  | courses    | value,  |         | showing  |     |     |     |     |     |     |     |     |     |     |     |     |
(cid:120)  Data Flow Diagram
|            |        |          |             |     |         |     |      | Pianificazione e stima agile |     |     |     |     |     | 14  |     |     | Luca Mainetti |     |
| ---------- | ------ | -------- | ----------- | --- | ------- | --- | ---- | ---------------------------- | --- | --- | --- | --- | --- | --- | --- | --- | ------------- | --- |
| lecturers  | name,  | showing  | classroom,  |     | verify  |     | the  |                              |     |     |     |     |     |     |     |     |               |     |
username and password (login).

(cid:120)  The number of logic file = 5
| Namely  | :  lecturer,  | courses  | value,  | subject,  | classroom,  |     |     |     |     |     |     |     |     |     |     |     |     |     |
| ------- | ------------- | -------- | ------- | --------- | ----------- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- |
student.
(cid:120)  The number of external interface = 0

3

Step 4: DFD model International Journal of Computer Applications (0975 – 8887)
Volume 70– No.10, May 2013
Then the function point of academic system based on
Students
structured modeling can be calculated :
NIM, Password
FP = CFP x ( 0.65 + 0.01 x RCAF )
1
Semester Semester = 163 x ( 0.65 + 0.01 x 46 )
Login
= 180.93
Semester
Code & Course’s
4 2 Code & Course’s 6. CONCLUSIONS
Name
Temporary Courses Name
Fill The Study
KRS Lecturer, amount of SKS Plan Card View Schedule Lecturer Courses
Schedule
Time & Rooms (KRS) List of Course, Time,
Room, Lecturer Time & Rooms From this paper can be taken several conclusions including:
3
Code & Course’s
Prerequisite
View The Name
Confirmation Transcripts 1. Function point analysis method can serve as an alternative
Value of Study
Grade, Amount of
SKS, GPA to calculating the volume of software system based on the
complexity, both for the object-oriented model as well as
Fig 5 : DFD of Academic System
a structured model.
(cid:120) Function Point Calculation
2. The use of function point analysis method requires an
Pianificazione e stima agile 15 Luca Mainetti
experienced professional intervention because its very
Same as in UML, function point calculation of structured
subjective calculations.
model can be done by mapping ERD and DFD that have
3. Due to the more calculation based on data processing
previously built into the formula of function point, and the
representation, function point analysis method must also
results of the two diagrams can be analyzed as follows :
supported additional data to strengthen the estimated of
(cid:120) The number of input application = 4
software system volume that have been produced.
Namely : login, filling KRS, checking the courses
schedule, checking the courses value.
4. Function point that is produced for object-oriented and
(cid:120) The number of output application = 3
structured model not significantly different, where
Namely : KRS, courses schedule, transcripts
function point of object-oriented is 174.64 and function
(cid:120) The number of online query = 9
point of structured model is 180.93. So it can be stated
Namely : login, showing courses schedule, filling
that the use of object-oriented method or structure method
KRS, checking KRS, showing courses value, showing
quite good to give an idea has the estimation results of the
lecturers name, showing classroom, checking
process estimation.
transcript, updating KRS.
7. REFERENCES
(cid:120) The number of logic file = 6
Namely : lecturer, courses value, subject, classroom,
[1] A. Zivkovic, R. Ivan, and H. Marjan, “Automated
student, time
Software Size Estimation based on Function Points using
(cid:120) The number of external interface = 0
UML Models”, Information and Software Technology,
Elseiver, 2005
Table 5. CFP Calculation of Academic System based
on Structural Model [2] T. Fetcke, A. Abran, and T. Nguyen, “Mapping The OO-
Jacobsen Approach to Function Points”, Proceedings of
Tools 23’97 – Technology of Object Oriented Language
and Systems, IEEE Computer Society Press, California,
1998
[3] K.v.d. Berg, D. Ton, and O. Rogier, “Functional Size
Measurement Applied to UML-base User Requirements”,
Retrievable from doc.utwente.nl, 2005
[4] Anonymous, “UML 2.0 Superstructure (draft)”,
Retrievable from www.omg.org , 2003
[5] M.D. Kusrini, and Iskandar, “Pengukuran Volume
Software berdasarkan Kompleksitasnya dengan Metode
Table 6. RCAF Calculation of Academic System based
Function Point”, Retrievable from dosen.amikom.ac.id,
on Structural Model
2006
[6] Cah, “The Function Point Method”, Pearson Education
Limited, Retrievable from www.cs.nott.ac.uk, 2004
4

Data Flow Diagrams
Pianificazione e stima agile Luca Mainetti

Data Flow Diagrams (DFDs)
! A semi-formal operational specification
! System viewed as collection of data manipulated by
“functions”
! Data can be persistent
– they are stored in data repositories
! Data can flow
– they are represented by data flows
! DFDs have a graphical notation
Pianificazione e stima agile 17 Luca Mainetti

Graphical notation
– Bubbles represent functions
– Arcs represent data flows
– Open boxes represent persistent store
– Closed boxes represent I/O interaction
The function symbol
The input device symbol
The data flow symbol
The output device symbol
The data store symbol
Pianificazione e stima agile 18 Luca Mainetti

Example

|     | b  a  | d   |     |     |
| --- | ----- | --- | --- | --- |
c
specifies evaluation of
|     | +    | *   | +   |     |
| --- | ---- | --- | --- | --- |
(a + b) * (c + a * d)
*
| Pianificazione e stima agile |     |     | 19  | Luca Mainetti |
| ---------------------------- | --- | --- | --- | ------------- |

A construction “method” (1)
1. Start from the “context” diagram
Input
Output
1
1
Input
information
Output
2
2
...
...
system
Input
n
Output
m
Pianificazione e stima agile 20 Luca Mainetti

A construction “method” (2)
2. Proceed by refinements until you reach
“elementary” functions (preserve balancing)
| Pianificazione e stima agile | 21  | Luca Mainetti |
| ---------------------------- | --- | ------------- |

A library example
| Pianificazione e stima agile | 22  | Luca Mainetti |
| ---------------------------- | --- | ------------- |

Refinement of “Get a book”
| Pianificazione e stima agile | 23  | Luca Mainetti |
| ---------------------------- | --- | ------------- |

Patient monitoring systems
The purpose is to monitor the patients’ vital factors--blood,
pressure, temperature, …--reading them at specified frequencies
from analog devices and storing readings in a DB. If readings fall
outside the range specified for patient or device fails an alarm
must be sent to a nurse. The system also provides reports.
Nurse
Report
Request
Report
Clinical
Patient
Patient Nurse
Data
Monitoring
Alarm
Recent data
Data for report Persistent data
Pianificazione e stima agile 24 Luca Mainetti

A refinement
Patient archive
Report
Nurse
Recent
Request
Data for
Data
Report
Generate
Update
Report
archive
Report
Formatted data
Central Nurse
Monitoring Alarm
Limits Patient data
Local
Clinical
Patient
Monitoring Data
Limits for patient
Pianificazione e stima agile 25 Luca Mainetti

More refinement
Patient
Pressure
data
Limits decode
Temperature
Check
limit
violations Pulse
Pressure, pulse…
Result
Format
Date
clock
data produce
Time
message
Formatted data
alarm
Pianificazione e stima agile 26 Luca Mainetti

Mapping UML, EER, and DFD
! The number of input application = 4
– Login, filling KRS, checking the courses schedule, checking the courses
value.
! The number of output application = 3
– Namely : KRS, courses schedule, transcripts
! The number of online query = 9
– Login, showing courses schedule, filling KRS, checking KRS, showing
courses value, showing lecturers name, showing classroom, checking
transcript, updating KRS.
! The number of logic file = 6
– Lecturer, courses value, subject, classroom, student, time
! The number of external interface = 0
Pianificazione e stima agile 27 Luca Mainetti

International Journal of Computer Applications (0975 – 8887)
Volume 70– No.10, May 2013
Then the function point of academic system based on
Students
structured modeling can be calculated :
NIM, Password
FP = CFP x ( 0.65 + 0.01 x RCAF )
1
Semester Semester = 163 x ( 0.65 + 0.01 x 46 )
Login
= 180.93
Semester
Code & Course’s
4 2 Code & Course’s 6. CONCLUSIONS
Name
Temporary Courses Name
Fill The Study
KRS Lecturer, amount of SKS Plan Card View Schedule Lecturer Courses
Schedule
Time & Rooms (KRS) List of Course, Time,
Room, Lecturer Time & Rooms From this paper can be taken several conclusions including:
3
Code & Course’s
Prerequisite View The Name
Confirmation Transcripts 1. Function point analysis method can serve as an alternative
Value of Study
Grade, Amount of
SKS, GPA to calculating the volume of software system based on the
complexity, both for the object-oriented model as well as
Fig 5 : DFD of Academic System
a structured model.
(cid:120) Function Point Calculation
2. The use of function point analysis method requires an
experienced professional intervention because its very
Same as in UML, function point calculation of structured
subjective calculations.
model can be done by mapping ERD and DFD that have
3. Due to the more calculation based on data processing
previously built into the formula of function point, and the
representation, function point analysis method must also
results of the two diagrams can be analyzed as follows :
supported additional data to strengthen the estimated of
(cid:120) The number of input application = 4
software system volume that have been produced.
Namely : login, filling KRS, checking the courses
schedule, checking the courses value.
4. Function point that is produced for object-oriented and
(cid:120) The number of output application = 3
structured model not significantly different, where
Namely : KRS, courses schedule, transcripts
function point of object-oriented is 174.64 and function
(cid:120) The number of online query = 9
point of structured model is 180.93. So it can be stated
Namely : login, showing courses schedule, filling
that the use of object-oriented method or structure method
KRS, checking KRS, showing courses value, showing
quite good to give an idea has the estimation results of the
lecturers name, showing classroom, checking
process estimation.
transcript, updating KRS.
7. REFERENCES
(cid:120) The number of logic file = 6
Namely : lecturer, courses value, subject, classroom,
[1] A. Zivkovic, R. Ivan, and H. Marjan, “Automated
student, time
Software Size Estimation based on Function Points using
(cid:120) The number of external interface = 0
Sum of UFP
UML Models”, Information and Software Technology,
Elseiver, 2005
Table 5. CFP Calculation of Academic System based
on Structural Model [2] T. Fetcke, A. Abran, and T. Nguyen, “Mapping The OO-
Jacobsen Approach to Function Points”, Proceedings of
Tools 23’97 – Technology of Object Oriented Language
and Systems, IEEE Computer Society Press, California,
U
1998
[3] K.v.d. Berg, D. Ton, and O. Rogier, “Functional Size
Measurement Applied to UML-base User Requirements”,
Retrievable from doc.utwente.nl, 2005
[4] Anonymous, “UML 2.0 Superstructure (draft)”,
Retrievable from www.omg.org , 2003
U
[5] M.D. Kusrini, and Iskandar, “Pengukuran Volume
Software berdasarkan Kompleksitasnya dengan Metode
Table 6. RCAF Calculation of Academic System based
Function Point”, Retrievable from dosen.amikom.ac.id,
on Structural Model
2006
Pianificazione e stima agile 28 Luca Mainetti
[6] Cah, “The Function Point Method”, Pearson Education
Limited, Retrievable from www.cs.nott.ac.uk, 2004
4

Calculation of the AFPs
N. VAF Factor Value
| 1 Data Communications         | 3   |     |
| ----------------------------- | --- | --- |
| 2 Distributed Data Processing | 4   |     |
| 3 Performance                 | 4   |     |
AFP = UFP x ( 0.65 +
| 4 Heavily Used Configuration | 3   |     |
| ---------------------------- | --- | --- |
| 5 Transaction Rate           | 2   |     |
0.01 x VAF ) =
| 6 On-Line Data Entry  | 5   |     |
| --------------------- | --- | --- |
| 7 End-user Efficiency | 5   |     |
163 x ( 0.65 + 0.01 x
| 8 Online Update      | 4   |     |
| -------------------- | --- | --- |
| 9 Complex Processing | 2   |     |
46 ) = 180.93
| 10 Reusability       | 4   |     |
| -------------------- | --- | --- |
| 11 Installation Ease | 2   |     |
| 12 Operational Ease  | 4   |     |
| 13 Multiple Sites    | 2   |     |
| 14 Facilitate Change | 2   |     |
TOTAL 46
| Pianificazione e stima agile | 29  | Luca Mainetti |
| ---------------------------- | --- | ------------- |

|     | 	             | QSM	SLOC/FP	Data	 |         |      |       |
| --- | ------------- | ----------------- | ------- | ---- | ----- |
|     | 	Language	    | Avg	              | Median	 | Low	 | High	 |
|     | ABAP	(SAP)	*	 | 28	               | 18	     | 16	  | 60	   |
|     | ASP*	         | 51	               | 54	     | 15	  | 69	   |
|     | Assembler	*	  | 119	              | 98	     | 25	  | 320	  |
|     | Brio	+	       | 14	               | 14	     | 13	  | 16	   |
|     | C	*	          | 97	               | 99	     | 39	  | 333	  |
|     | C++	*	        | 50	               | 53	     | 25	  | 80	   |
Empirical
|     | C#	*	                       | 54	 | 59	 | 29	 | 70	  |
| --- | --------------------------- | --- | --- | --- | ---- |
|     | COBOL	*	                    | 61	 | 55	 | 23	 | 297	 |
|     | Cognos	Impromptu	Scripts	+	 | 47	 | 42	 | 30	 | 100	 |
SLOC/FP
|     | Cross	System	Products	(CSP)	+	 | 20	 | 18	 | 10	 | 38	  |
| --- | ------------------------------ | --- | --- | --- | ---- |
|     | Cool:Gen/IEF	*	                | 32	 | 24	 | 10	 | 82	  |
|     | Datastage	                     | 71	 | 65	 | 31	 | 157	 |
relation for
|     | Excel	*	 | 209	 | 191	 | 131	 | 315	 |
| --- | -------- | ---- | ---- | ---- | ---- |
|     | Focus	*	 | 43	  | 45	  | 45	  | 45	  |
|     | FoxPro	  | 36	  | 35	  | 34	  | 38	  |
different
|              | HTML	*	         | 34	 | 40	 | 14	 | 48	  |
| ------------ | --------------- | --- | --- | --- | ---- |
|              | J2EE	*	         | 46	 | 49	 | 15	 | 67	  |
| programming  | Java	*	         | 53	 | 53	 | 14	 | 134	 |
|              | JavaScript	*	   | 47	 | 53	 | 31	 | 63	  |
|              | JCL	*	          | 62	 | 48	 | 25	 | 221	 |
| languages    | LINC	II	        | 29	 | 30	 | 22	 | 38	  |
|              | Lotus	Notes	*	  | 23	 | 21	 | 19	 | 40	  |
|              | Natural	*	      | 40	 | 34	 | 34	 | 53	  |
|              | .NET	*	         | 57	 | 60	 | 53	 | 60	  |
|              | Oracle	*	       | 37	 | 40	 | 17	 | 60	  |
|              | PACBASE	*	      | 35	 | 32	 | 22	 | 60	  |
|              | Perl	*	         | 24	 | 15	 | 15	 | 60	  |
|              | PL/1	*	         | 64	 | 80	 | 16	 | 80	  |
|              | PL/SQL	*	       | 37	 | 35	 | 13	 | 60	  |
|              | Powerbuilder	*	 | 26	 | 28	 | 7	  | 40	  |
|              | REXX	*	         | 77	 | 80	 | 50	 | 80	  |
|              | Sabretalk	*	    | 70	 | 66	 | 45	 | 109	 |
|              | SAS	*	          | 38	 | 37	 | 22	 | 55	  |
|              | Siebel	*	       | 59	 | 60	 | 51	 | 60	  |
|              | SLOGAN	*	       | 75	 | 75	 | 74	 | 75	  |
|              | SQL	*	          | 21	 | 21	 | 13	 | 37	  |
30
|     | VB.NET	*	 | 52	 | 60	 | 26	 | 60	 |
| --- | --------- | --- | --- | --- | --- |
Pianificazione e stima agile Visual	Basic	*	 42	 44	 Luca 2   0 M 	 ainetti 60

Agile Estimation
Pianificazione e stima agile Luca Mainetti

Agile estimation
! Project or Proposal level
– Is the one which uses Function Point Analysis during the initial
phases of the Project development
! Release Level
– Includes assigning the story points to the user stories that can help
in defining the order of the user stories based on the priority
! Sprint Level
– Is the one where the user stories are broken into the tasks and
estimated hours are assigned to the tasks according to their
complexity
Pianificazione e stima agile 32 Luca Mainetti

Story point estimation
! Analyze all user stories and identify the base or reference
story. It is important for doing relative sizing
! Pick another story from the current Product Backlog and the
team members are free to discuss any questions or doubts
with the Product Owner, while understanding the
requirements of the story
! Make a list of the things to be taken care while
implementing the user story
Pianificazione e stima agile 33 Luca Mainetti

Story point estimation
! Do relative sizing for the story selected
– If it requires same amount of work and effort, then assign it the same
number of points, as assigned to the reference story
! Consensus
– Reach a consensus with all the participants to finalize the relative
size for selected user story as per the definition of done
! Verification
– After relative sizing of all the product backlog items have been done,
ensure that all the user stories with same number of points assigned
to them require same effort
Pianificazione e stima agile 34 Luca Mainetti

Agile estimation tools
! Planning poker
! T-Shirt sizes
! Dot voting
! Bucket system
! Large/Uncertain/Small
! Affinity mapping
! Ordering method
Pianificazione e stima agile 35 Luca Mainetti

Planning poker
! Each estimator is having a
set of Planning Poker
Cards of values:
0,1,2,3,5,8,13,20,40 and
100
! These values represent
story points
! A good technique when
small number of items is to
be estimated in a small
team
Pianificazione e stima agile 36 Luca Mainetti

T-Shirt sizes
! Items are estimated in T-
shirt sizes: XS (Extra
Small), S (Small), M
(Medium), L (Large), XL
(Extra Large)
! It is a good technique to
give a rough estimation of
the large backlog of items
! Absolutely not so precise
Pianificazione e stima agile 37 Luca Mainetti

Dot voting
! Ranking method to decide
the order of the Product
Backlog from the highest
priority items to lowest
! All the stakeholders are
asked to give their votes on
the items they prefer
! All stakeholders are given
4 to 5 dots
Pianificazione e stima agile 38 Luca Mainetti

Bucket system
! Good technique for large
number of items and large
number of participants
! Different buckets are
created with values: 0,1,2,
3, 4, 5, 8,13, 20, 30,
50,100, 200
! The stories need to be
placed within these
buckets
Pianificazione e stima agile 39 Luca Mainetti

Large/Uncertain/Small
! Simplification of bucket
system: Large, Small and
Uncertain
! The participants are asked
to place the items in one of
the categories starting from
simple user stories
! Good technique when
comparable items are in
the Product Backlog
Pianificazione e stima agile 40 Luca Mainetti

Affinity mapping
! First step is silent relative
sizing
! Editing of wall and
discussion
! Placing items in correct
locations
! The Product Owner helps
participants in highlighting
discrepancy
! Good technique for small
teams
Pianificazione e stima agile 41 Luca Mainetti

Ordering method
! For large number of items and small teams
! It gives accurate relative sizes for the product backlog items
! A scale is prepared ranging from low to high. All the items
are placed randomly on it. Each participant is asked to
move any one item on the scale, at one time. The
movement can be one up, one down or pass the turn to
another member.
! This continues until all the participants are satisfied and
don’t want to move any item on the scale
Pianificazione e stima agile 42 Luca Mainetti

References
! IFPUG, International Function Points User Group,
https://ifpug.org
! D. Longstreet, Fundamentals of Function Point Analysis,
https://www.math.unipd.it/~tullio/IS-
1/2004/Approfondimenti/Function_Point_Analysis.pdf
! MK II Function Point Analysis Counting Practices Manual
version 1.3.1,
https://www.inf.ufpr.br/andrey/ci221/docs/mkiir131.pdf
Pianificazione e stima agile 43 Luca Mainetti