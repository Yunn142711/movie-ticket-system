const api = "http://localhost:8080/api/bookings";

const movieApi = "http://localhost:8080/api/movies";

// Page စဖွင့်တာနဲ့ List တွေပြမယ်

loadMovies();

loadBookings();

// ---------- BOOKING FORM ----------

document.getElementById("bookingForm").addEventListener("submit", function(e) {

   e.preventDefault();

   const id = document.getElementById("bookingId").value;

   const booking = {

       customerName: document.getElementById("customerName").value,

       movieName: document.getElementById("movieName").value,

       seatNumber: document.getElementById("seatNumber").value,

       bookingDate: document.getElementById("bookingDate").value

   };

   const method = id ? "PUT" : "POST";

   const url = id ? api + "/" + id : api;

   fetch(url, {

       method: method,

       headers: {

           "Content-Type": "application/json"

       },

       body: JSON.stringify(booking)

   })

   .then(() => {

       document.getElementById("bookingForm").reset();

       document.getElementById("bookingId").value = "";

       loadBookings();

   });

});

// Booking List ပြမယ်

function loadBookings() {

   fetch(api)

       .then(response => response.json())

       .then(data => {

           let rows = "";

           data.forEach(booking => {

               rows += `
<tr>
<td>${booking.id}</td>
<td>${booking.customerName}</td>
<td>${booking.movieName}</td>
<td>${booking.seatNumber}</td>
<td>${booking.bookingDate}</td>
<td>
<button class="edit-btn"

                           onclick="editBooking(

                           ${booking.id},

                           '${booking.customerName}',

                           '${booking.movieName}',

                           '${booking.seatNumber}',

                           '${booking.bookingDate}'

                           )">

                           Edit
</button>
<button class="delete-btn"

                           onclick="deleteBooking(${booking.id})">

                           Delete
</button>
</td>
</tr>

               `;

           });

           document.getElementById("bookingTable").innerHTML = rows;

       });

}

// Delete

function deleteBooking(id){

   if(confirm("Are you sure?")){

       fetch(api + "/" + id,{

           method:"DELETE"

       })

       .then(()=>loadBookings());

   }

}

// Edit

function editBooking(id, customerName, movieName, seatNumber, bookingDate){

   document.getElementById("bookingId").value = id;

   document.getElementById("customerName").value = customerName;

   document.getElementById("movieName").value = movieName;

   document.getElementById("seatNumber").value = seatNumber;

   document.getElementById("bookingDate").value = bookingDate;

}

// ---------- MOVIE FORM ----------

document.getElementById("movieForm").addEventListener("submit", function(e) {

   e.preventDefault();

   const movie = {

       title: document.getElementById("movieTitle").value,

       genre: document.getElementById("movieGenre").value,

       duration: document.getElementById("movieDuration").value

   };

   fetch(movieApi, {

       method: "POST",

       headers: {

           "Content-Type": "application/json"

       },

       body: JSON.stringify(movie)

   })

   .then(() => {

       document.getElementById("movieForm").reset();

       loadMovies();

   });

});

// Movie List ပြမယ် (table + dropdown ၂ ခုစလုံး update လုပ်)

function loadMovies() {

   fetch(movieApi)

       .then(response => response.json())

       .then(data => {

           let rows = "";

           let options = `<option value="">-- Select Movie --</option>`;

           data.forEach(movie => {

               rows += `
<tr>
<td>${movie.id}</td>
<td>${movie.title}</td>
<td>${movie.genre || ""}</td>
<td>${movie.duration || ""}</td>
<td>
<button class="delete-btn"

                           onclick="deleteMovie(${movie.id})">

                           Delete
</button>
</td>
</tr>

               `;

               options += `<option value="${movie.title}">${movie.title}</option>`;

           });

           document.getElementById("movieTable").innerHTML = rows;

           const currentValue = document.getElementById("movieName").value;

           document.getElementById("movieName").innerHTML = options;

           document.getElementById("movieName").value = currentValue;

       });

}

// Delete Movie

function deleteMovie(id){

   if(confirm("Delete this movie?")){

       fetch(movieApi + "/" + id,{

           method:"DELETE"

       })

       .then(()=>loadMovies());

   }

}
 