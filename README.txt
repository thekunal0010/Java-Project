========================================
  EVENT MANAGEMENT SYSTEM - README
========================================

A simple Java Web Application (Servlet-based)
Topics covered from your syllabus:
  - Constructor & Method Overloading
  - Inheritance (Abstract class + subclass)
  - Packages
  - Abstract Classes
  - Multiple Inheritance via Interfaces
  - User-Defined Exception Handling
  - String Operations
  - Generic Classes
  - Runnable Threads
  - File Read & Write

========================================
  PRE-REQUISITES
========================================

1. Java JDK 8 or higher
   Download: https://www.oracle.com/java/technologies/downloads/
   Verify: Run "java -version" in terminal/cmd

2. Apache Tomcat 9 (recommended)
   Download: https://tomcat.apache.org/download-90.cgi
   Extract to a folder, e.g., C:\tomcat9  or  /opt/tomcat9

3. Apache Ant (for building)
   Download: https://ant.apache.org/bindownload.cgi
   OR use the manual steps below if Ant is not available.

========================================
  PROJECT STRUCTURE
========================================

EventManagement/
├── src/
│   └── com/events/
│       ├── EventServlet.java          (Main Servlet)
│       ├── model/
│       │   ├── AbstractEvent.java     (Abstract class - Topic 5)
│       │   ├── Event.java             (Inheritance + Interfaces - Topics 3,6)
│       │   ├── Manageable.java        (Interface - Topic 6)
│       │   └── Notifiable.java        (Interface - Topic 6)
│       ├── service/
│       │   └── EventService.java      (Business logic, Threads - Topics 4,10)
│       ├── exception/
│       │   └── EventException.java    (User-defined exception - Topic 7)
│       └── util/
│           ├── FileUtil.java          (File Read/Write - Topics 11,12)
│           └── Pair.java              (Generic class - Topic 9)
├── web/
│   ├── index.html
│   └── WEB-INF/
│       └── web.xml
├── build.xml
└── README.txt  (this file)

========================================
  HOW TO BUILD AND RUN
========================================

---------- METHOD 1: Using Apache Ant ----------

Step 1: Set CATALINA_HOME environment variable to your Tomcat folder.
  Windows:  set CATALINA_HOME=C:\tomcat9
  Linux/Mac: export CATALINA_HOME=/opt/tomcat9

Step 2: Open a terminal/command prompt in the EventManagement folder.

Step 3: Run:
  ant build

Step 4: This creates:  dist/EventManagement.war

Step 5: Copy EventManagement.war to Tomcat's webapps folder:
  Windows:  copy dist\EventManagement.war C:\tomcat9\webapps\
  Linux/Mac: cp dist/EventManagement.war /opt/tomcat9/webapps/

Step 6: Start Tomcat:
  Windows:  C:\tomcat9\bin\startup.bat
  Linux/Mac: /opt/tomcat9/bin/startup.sh

Step 7: Open browser and go to:
  http://localhost:8080/EventManagement/


---------- METHOD 2: Manual Compile (No Ant) ----------

Step 1: Create output directories:
  mkdir -p build/WEB-INF/classes
  mkdir -p build/WEB-INF/data

Step 2: Compile all Java files (replace TOMCAT_HOME with your Tomcat path):
  Windows:
    javac -cp "C:\tomcat9\lib\servlet-api.jar" -d build/WEB-INF/classes src/com/events/model/*.java src/com/events/exception/*.java src/com/events/util/*.java src/com/events/service/*.java src/com/events/EventServlet.java

  Linux/Mac:
    javac -cp "/opt/tomcat9/lib/servlet-api.jar" -d build/WEB-INF/classes src/com/events/model/*.java src/com/events/exception/*.java src/com/events/util/*.java src/com/events/service/*.java src/com/events/EventServlet.java

Step 3: Copy web files:
  Copy web/index.html  ->  build/index.html
  Copy web/WEB-INF/web.xml  ->  build/WEB-INF/web.xml

Step 4: Create WAR file:
  cd build
  jar -cvf ../EventManagement.war .
  cd ..

Step 5: Copy EventManagement.war to Tomcat's webapps/ folder.

Step 6: Start Tomcat and visit:
  http://localhost:8080/EventManagement/


---------- METHOD 3: Using Eclipse IDE ----------

Step 1: Open Eclipse -> File -> New -> Dynamic Web Project
  Name: EventManagement

Step 2: Copy src/com folder into the project's src folder.

Step 3: Copy web/WEB-INF/web.xml into WebContent/WEB-INF/
        Copy web/index.html into WebContent/

Step 4: Right-click project -> Run As -> Run on Server
  Select your Tomcat server.

Step 5: Visit: http://localhost:8080/EventManagement/


---------- METHOD 4: Using IntelliJ IDEA ----------

Step 1: File -> New -> Project from Existing Sources
  Select the EventManagement folder.

Step 2: Add Tomcat server:
  Run -> Edit Configurations -> + -> Tomcat Server -> Local
  Set Tomcat home. Under Deployment tab: + Artifact -> EventManagement:war

Step 3: Click Run.

Step 4: Visit: http://localhost:8080/EventManagement/

========================================
  USING THE APPLICATION
========================================

1. ADDING AN EVENT:
   - Fill in the form at the top: Name, Date, Venue, Capacity,
     Organizer Email, Event Type.
   - Click "Add Event".

2. VIEWING EVENTS:
   - All events appear in the table below the form.

3. UPDATING STATUS:
   - Use the dropdown next to each event to change its status
     (Upcoming / Ongoing / Completed / Cancelled).
   - Click the checkmark button to save.

4. DELETING AN EVENT:
   - Click the red X button next to an event.
   - Confirm the deletion prompt.

5. SEARCHING EVENTS:
   - Type a keyword in the search bar and click Search.
   - Searches by name, venue, or event type.
   - Click "All Events" to reset.

========================================
  DATA STORAGE
========================================

Events are saved in a plain text file:
  <Tomcat>/webapps/EventManagement/WEB-INF/data/events.txt

Each line = one event in CSV format.
Data persists between server restarts.

========================================
  TROUBLESHOOTING
========================================

- "ClassNotFoundException: com.events.EventServlet"
  -> Make sure compilation succeeded and classes are in WEB-INF/classes

- "Port 8080 already in use"
  -> Change port in <TOMCAT>/conf/server.xml or stop other services

- Page not loading
  -> Check Tomcat is running: http://localhost:8080 should show Tomcat page

========================================
