FROM gcr.io/distroless/java17-debian13:nonroot
WORKDIR /app
COPY target/devops-project-2-0.0.1-SNAPSHOT.jar /app/app.jar
ENV PORT=8080
EXPOSE 8080
CMD ["/app/app.jar"]
