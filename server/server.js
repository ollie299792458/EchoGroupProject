#!/usr/bin/env node

const http = require("http");
const https = require("https");

const PORT = process.argv[2] || 8080;

const API_HOST = "uk-imgate.vw.informetis.com";
const API_VER = "0.1";
const AUTH = "imSP 0055:llqBRq5zr4QSDsN4FO2y";

var server = http.createServer((request, response) => {
  let url = request.url;
  console.log("Received request: ", url);

  request.pause();

  // URL filed to parse so handled it manually.
  if (url.startsWith("/observed_data")) {
    let options = {
      hostname: API_HOST,
      path: `/${API_VER}/${url}`,
      headers: {
        "Authorization": AUTH
      }
    };

    let connector = https.request(options, (serverResponse) => {
      console.log("Received response for " + url);
      console.log("Response headers: ", serverResponse.headers);

      serverResponse.pause();

      serverResponse.headers["access-control-allow-origin"] = "*";

      response.writeHeader(serverResponse.statusCode, serverResponse.headers);
      // Pipe the response back to the client.
      serverResponse.pipe(response, { end: true });

      serverResponse.resume();
      console.log("\n\n");
    });
    connector.on("error", console.error);

    // Pipe the whole request to the API server.
    request.pipe(connector, {end:true});
  } else {
    console.log("Unsupported request. Ignoring.\n");
  }

  request.resume();
});

console.log("Listening on http://localhost:%s", PORT);

server.on("clientError", (err, socket) => {
  socket.end("HTTP/1.1 400 Bad Request\n\n");
});

server.on("close", () => {
  console.error("Server closing.\n\n");
})

server.listen(PORT);
