Meeting Minute Format

[GROUP 4 F]
[date mm-dd-yyyy]
[Meeting Time]

Meeting Agenda:

Meeting Objectives:

Define the purpose of the meeting.


[Insert time when the meeting officially began].
Agenda Items:

List the agenda items in the order they were discussed.
Discussion and Decisions:

For each agenda item, record key points discussed, decisions made, and action items assigned.
Item 1:
Discussion: [Summarize key discussion points]
Decisions: [Note any decisions made]
Action Items: [List tasks assigned with responsible parties and deadlines]
Item 2:
Discussion: [Summarize key discussion points]
Decisions: [Note any decisions made]
Action Items: [List tasks assigned with responsible parties and deadlines]
[Continue for all agenda items]
New Business:

If there are any new items brought up during the meeting that were not on the agenda, record them here.
Announcements:

Any announcements made during the meeting.
Next Meeting:

Discuss and set the date, time, and location for the next meeting if applicable.
Meeting End Time:

[Insert time when the meeting concluded].
Meeting Adjourned By:

Name of the person who officially ended the meeting.
Attachments:

If there are any documents or materials discussed during the meeting, list them here with links or references.
Action Items:

Time Concluded: 
Meeting Adjourned: 

Attendees:
- name: 
- uid: 

[Additional Notes or Comments]

#################################################################################################################

[GROUP 4 F]
[09-07-2023]
[4pm]

Meeting Agenda:
inital development

Meeting Objectives:
finalise features/rules of game
figure out gitlab and agile
assign research task for deciding the framework


Agenda Items:
Movement
Map
Enemies


List the agenda items in the order they were discussed.
Discussion and Decisions:

For each agenda item, record key points discussed, decisions made, and action items assigned.
Item 1: Map
Discussion: [map is the physical area which can be interacted with, ei sandbox]
Decisions: [static sandbox maze, possible feature: dynamic radar, player interaction takes place in viewport]
Action Items: [List tasks assigned with responsible parties and deadlines]

Item 2: Enemies
Discussion: [decided enemy interation with player]
Decisions: [enemies spawn randomly offscreen when player is in range, if enemie is off screen for x amount of time despawn] 
[when enemy aproach player range, player is forced into battle mode with battle ui and must interact with enemy.]
[enemy present a dialogue which hints players which text options to select. for example insulting dialogue options may damage the enemy but also raise its attack stat in turn. compliments may lower deffense stat but leave you vulnerable to insults.]
Action Items: [List tasks assigned with responsible parties and deadlines]
[Continue for all agenda items]

Item 3: Obstacles
Discussion: [decide how to setup obstacles]
Decisions: [obstacles are part of the environment (map different per level) and dynamic obstacles which follow a predetermined path which stun and damage the player when in contact. dynamic obstacles act like enemies as they only animate/interact when in viewport, show hide spikes which activate at a logical timing (tickis) player has to physically move to activate ticks so that the spikes time out and then allow the player to move past. player also has to account for spike not active time so that they can move past.]
Action Items: [List tasks assigned with responsible parties and deadlines]
[Continue for all agenda items]

Item 4: Movement
Discussion: [how should movement be used]
Decisions: [can move 4 axis and veiwport follows player centered]
Action Items:

Item 5: Inventory
Discussion: [what is stored inside an inventory, list based]
Decisions: [on person backpack which can be accessed at all times, external chest which spawns in a specifed location each level, eg item stored in lv1 can be ]
Action Items:

find good framework

New Business:

If there are any new items brought up during the meeting that were not on the agenda, record them here.

Announcements: [before next meeting, reaserach git (everyone) research agile (colin), reaserch java frameworks (kevin, quoc), transfer game features into user stories] 

Any announcements made during the meeting.

Next Meeting: 09-12-2023

Discuss and set the date, time, and location for the next meeting if applicable.
Meeting End Time: [6pm]
Meeting Adjourned: [Quoc Nguyen]

Attendees:
- name: Quoc Nguyen
- uid: u7108792

- name: Xuesi Peng
- uid: u7446077

- name: Kevin Zhu
- uid: u7338066

- name: Muhammad Hafizh Hasyim
- uid: u7316882

[Additional Notes or Comments]

--------------------------------------------------------------
Meeting 1 (summarised)

Date: Tuesday, 12 September 2023
Time: 4:00 PM - 6:00 PM

Absent: none

Goal of Meeting:
Brainstorm ideas for features for the games and get everyone on the same page for the assignment.

Main Discussion: <br> The primary discussion revolved around brainstorming the additional features to implement and how to design the game skeleton.

Final Decision: <br> After a thorough discussion, the team reached a decision to use some sort of Tile system for the game. We also agreed on potential features but we're keeping it simple for now and just do more research to familiarise ourselves on how to do the assignment.

Action Items After Meeting:
- Everyone will research on Git and other DevOps related research.
- Colin will research on the Agile development process and how to implement it for future meetings
- Kevin and Steven will research on diferent possible frameworks and libraries to use for the game
- Hafizh will fill in the user stories features file.

--------------------------------------------------------------
Meeting 2

Date: Sunday, 17 September 2023
Time: 2:00 PM - 3:30 PM

Absent: none

Goal of Meeting:
To decide on the library/framework to use for our project.

Main Discussion: <br> The primary discussion revolved around selecting a library/framework for our project. We considered various aspects, including complexity, community support, and the availability of online resources for tutorials and forums related to the framework.

Outcome: <br> After a thorough discussion, the team reached a unanimous decision to use LibGDX as the game development framework.

Action Items After Meeting:
- Set up LibGDX for all team members.
- Create the initial game skeleton. Colin will lead this effort, with a focus on designing the map and interaction systems.
- Colin will also set up Jira for DevOps purposes.
- Start the 1st Sprint.

--------------------------------------------------------------
Meeting 3

Date: Friday, 22 September 2023
Time: 4:00 PM - 5:30 PM

Absent: none

Goal of Meeting:
Review game skeleton and assign tasks

Main Discussion: <br> All members reviewed the game skeleton to get familiar and discuss on how to implement the features. We decided to add features as different LibGDX Screens to easily compartmentalise the features and branch off. 

Outcome: <br> Colin will act as a guide for the 2nd Sprint as he is the most familiar will the tile game and other members will create branches and implement the features agreed upon.

Action Items After Meeting:
- Start the 2nd Sprint
- Kevin will implement the inventory system
- Hafizh will implement the dialogue screen
- Steven will implement the battle system

--------------------------------------------------------------
Meeting 4

Date: Monday, 25 September 2023
Time: 5:00 PM - 7:30 PM

Absent: none

Goal of Meeting:
Combine all features and help team problem solving for each feature

Main Discussion: <br> We started the meeting by doing a Stand-up to see how each member was going and discuss what is currently impeding our progress. After, we problem solved each other issues together. We all made some good progress and gained clarity.

Outcome: <br> Hafizh will finish his dialogue feature and other members will polish their features and create merge requests.

Action Items After Meeting:
- Each member improve the features they are working on.
- Close the issues and update Jira board to reflect our progress.
- Start the 3rd Sprint.

--------------------------------------------------------------
Meeting 5

Date: Wednesday, 27 September 2023
Time: 5:00 PM - 7:30 PM

Absent: none

Goal of Meeting:
Finish up technical side of thr project and split tasks for documentation side of the project.

Main Discussion: <br> The meeting started productively by merging all the different polished features to the game skeleton. Minor adjustments were made along the way to fix compatibility issues of the interaction between classes. These adjustments were made on the go with the meeting and branches for bug-fixing were made in consequent.

Outcome: <br> All members have individual tasks for documentation (Javadoc), removing code smell, adding JUnit4 tests, and all members will work together to make the GitLab wiki on Google Docs before moving it to GitLab.

Action Items After Meeting:
- Each member improve the readability of their code by adding Javadocs to their features and make JUnit4 tests.
- Create new issues reflecting the meeting outcome.
- Start the 4th and final Sprint.
- Work on the GitLab wiki together.

