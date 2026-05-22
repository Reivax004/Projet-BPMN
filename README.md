# Master Thesis Mgt System

There are two actors involved in the thesis management: a supervisor and a student. For this project, you need to create a new organization that simulates a university (.. UP1) and replace ACME.

## Master Thesis Management
Working on their master thesis, each student has 2 major reviews prior to be accepted for the master thesis defense:

1. **Review 1: Thesis Plan**
   In the beginning of the thesis, the title and the plan have to be sent to the supervisor. The supervisor reviews the plan and can approve it or can add the comments and ask for updates. 
   * **IF** the plan was rejected, the student has to update it answering the comments and has to send it for another review. 
   * **IF** the plan is approved, the student continues working on his thesis report.

2. **Review 2: Thesis Report**
   At the end of the master thesis – the thesis report has to be sent to the supervisor for the approval. The supervisor reviews the report and can approve it or can make the comments and ask for updates. 
   * **IF** the report was rejected, the student has to update it and to send it for another review. 
   * **IF** the report was approved by the supervisor, the thesis is accepted for the defense.

## Constraints
* **C1:** Only professors can supervise a master thesis
* **C2:** One professor can supervise several students
* **C3:** One student can be supervised by one professor only

## Bonus
* A student can attach a file for a review
* A supervisor CANNOT reject the plan or thesis without any comments.
* If the plan/report is approved, a student receives a notification by email
