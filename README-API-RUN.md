## Social Network API 

you can use below command to get the api into your local PC. 
Make sure whether you install the git into your local device or not

`git clone <repository url>` 

Pre-Requirement:
* Git
* Java 17
* IntelliJ IDEA
* Maven 3.9.3

Optional:

* Docker

**`BUILD`**

**_Steps:_** 
1. open the API through the IntelliJ IDEA.
2. Set correct Java version & Maven version to the IntelliJ IDEA like below

![2.png](img%2F2.png)

![1.png](img%2F1.png)
3. create the configuration like below and try to run that configuration. 
it'll build the API without any issue.

![3.png](img%2F3.png)

**Note:** if you want to build the API via command you can use the below command to 
build the project through the terminal.

`cd <project path>`

`mvn clean install -DskipTests=true`

**`RUN`**

you can follow the below command to run the API via Docker.

1. Install Docker into your local PC.
`docker login` (type your docker hub credentials to login.)
2. `docker build -t social-network:1.0.0 .` (Docker build)
3. `docker images` (List images)
4. `docker run -e TZ=Europe/Sofia -d -p 8080:8080 social-network:1.0.0` (Docker run)
5. `docker ps -a` (we can verify whether container is running or not).
6. Open the https://editor.swagger.io/ via browser and past the updated `social-network-swagger-update.yaml`
and try to call each endpoint through the swagger.

![7.png](img%2F7.png)

**Note:** if you're not familiar with the docker you can use below IntelliJ IDEA configuration
to run and build the API.

use the https://editor.swagger.io/ to run the endpoints with latest `social-network-swagger-update.yaml`


![3.png](img%2F3.png)

Further, if the build is success you can use below command to run the API via terminal if you're
not familiar with above steps.

`cd target` directory and run the jar file

`java -jar social-network-service.jar`

use the https://editor.swagger.io/ to run the endpoints with latest `social-network-swagger-update.yaml`

**`TEST`**

you can execute below command to verify the test result

`mvn test -Dtest="com.assignment.sn.**"`

**`DATABASE`**

If you want to access the database you have to run the API through 
the IntelliJ IDEA configuration since it will allow to access 
the h2 console via Google browser.

you can access the H2 DB via browser using below URL.

   http://localhost:8080/h2-console/

   username: sa

   password: sa

![6.png](img%2F6.png)

Please find the below postman collection for like/unlike endpoints

[social-network-api.postman_collection.json](social-network-api.postman_collection.json)

**[Reference]()**

![4.png](img%2F4.png)

![5.png](img%2F5.png)