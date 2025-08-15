# Step 1: Use an official Java runtime as the base image
FROM amazoncorretto:17.0.14

# Step 2: Set the working directory inside the container
WORKDIR /app

# Step 3: Copy the JAR file from the target folder to the working directory
COPY out/artifacts/moviePlatform_jar/moviePlatform.jar moviePlatform.jar

# Step 4: Expose the port your application will run on
EXPOSE 8099

# Step 5: Specify the command to run the application
ENTRYPOINT ["java", "-jar", "moviePlatform.jar"]