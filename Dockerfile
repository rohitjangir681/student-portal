# Use the official Tomcat 11 image with JDK 25
FROM tomcat:11-jdk25

# Remove the default Tomcat webapps to keep it clean
RUN rm -rf /usr/local/tomcat/webapps/*

# Copy your WAR file (from your target folder) into Tomcat's webapps
# Note: Maven will name your file based on your artifactId
COPY target/crud-app.war /usr/local/tomcat/webapps/ROOT.war

# Expose port 8080
EXPOSE 8080

# Start Tomcat
CMD ["catalina.sh", "run"]
