Chapter 2 Challenge: The Applet Archaeologist
Project: Chapter2_Challenge_Applet

1. Security:
   - Applets could NOT read or write files on the local computer.
   - Applets could NOT make arbitrary network connections to servers other than the one they were loaded from.

2. Modern Replacement:
   - HTML, CSS, and JavaScript have replaced Java Applets.
   - Example: A simple bouncing text animation can be done with JavaScript:
     <div id="text">YourNameHere</div>
     <script>
       let x = 0;
       const text = document.getElementById("text");
       setInterval(() => {
         x += 10;
         if (x > window.innerWidth) x = 0;
         text.style.position = "absolute";
         text.style.left = x + "px";
       }, 100);
     </script>

3. Legacy:
   - It is important for developers to know what applets are because they represent an early attempt at interactive web applications.
   - Understanding applets helps explain the evolution of web technologies and why modern solutions (HTML5, CSS3, JavaScript) are more secure, portable, and efficient.
