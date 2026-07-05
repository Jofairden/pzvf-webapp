# About the application
This is an application that uses Quarkus to serve the Postzegelveiling Friesland website.

It uses a frontend written in Typescript using Vite and VueJS and a backend written in Kotlin using Quarkus.

Both layers are glued together by having Vite output the frontend distribution to the `backend/src/main/resources/META-INF/resources` directory, which is natively served by Quarkus.

The frontend is still separately managed in its own directory and can even be started separately using Vite.

The Vite configuration adds the Quarkus backend as its own proxy, enabling the frontend to communicate with the backend at the `/api` subpath.

A major benefit of this approach is that the frontend can be developed and tested independently of the backend and vice versa,

on top of that the entire application can be deployed as a single JAR file leveraging Quarkus's native image capabilities.

And also because I primarily wanted to write the backend using Kotlin.

# Installation requirements
- Quarkus CLI
- Node
- Maven
- Typescript

## Installation instructions
### Windows
**Quarkus CLI**
`choco install quarkus-cli`

**Maven**
`choco install maven`

**NodeJS**
`choco install nodejs` 

**Typescript**
`npm install -g typescript`

### Mac
**Quarkus CLI**
`brew install quarkus-cli`

**Maven**
`brew install maven`

**NodeJS**
`brew install node`

**Typescript**
`npm install -g typescript`

### Linux
**Quarkus CLI**
`sudo apt install quarkus-cli`

**Maven**
`sudo apt install maven`

**NodeJS**
`sudo apt install nodejs`

**Typescript**
`sudo npm install -g typescript`

# Running the application
Run `npm run dev` to start the application from the root directory.
The application will be available at `http://localhost:8080`.

## Running the backend
The easiest way to run the backend is to use the Quarkus CLI with the command: `quarkus dev`.

## Running the frontend
The frontend can be run using `npm run dev` from the `frontend` directory.
The frontend will be available at `http://localhost:5173`.
**Note**: Running the frontend will proxy requests to the backend at `http://localhost:8080/api`. So you must start the backend in a separate terminal.