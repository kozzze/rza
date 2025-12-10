// Функция для загрузки списка автомобилей
function loadCars() {
    axios.get('http://localhost:8080/api/cars')
        .then(response => {
            const cars = response.data;
            const tableBody = document.querySelector("#cars-table tbody");
            tableBody.innerHTML = ''; // Очистка таблицы перед заполнением

            cars.forEach(car => {
                const row = document.createElement('tr');
                row.innerHTML = `
                    <td>${car.id}</td>
                    <td>${car.brand}</td>
                    <td>${car.country}</td>
                    <td>${car.year}</td>
                    <td>${car.engineVolume}</td>
                    <td>${car.price}</td>
                    <td>${car.status}<td>
                    <td>
                        <button onclick="deleteCar(${car.id})">Удалить</button>
                        <button onclick="fillUpdateForm(${car.id})">Обновить</button>
                    </td>
                `;
                tableBody.appendChild(row);
            });
        })
        .catch(error => console.error('Ошибка при загрузке данных:', error));
}

// Функция для добавления нового автомобиля
document.getElementById('add-car-form').addEventListener('submit', function(event) {
    event.preventDefault();

    const newCar = {
        brand: document.getElementById('brand').value,
        country: document.getElementById('country').value,
        year: document.getElementById('year').value,
        engineVolume: document.getElementById('engineVolume').value,
        price: document.getElementById('price').value,
        status: document.getElementById('status').value
    };

    axios.post('http://localhost:8080/api/cars', newCar)
        .then(response => {
            alert('Машина добавлена!');
            loadCars(); // Перезагружаем список машин
        })
        .catch(error => console.error('Ошибка при добавлении машины:', error));
});

// Функция для обновления данных машины
document.getElementById('update-car-form').addEventListener('submit', function(event) {
    event.preventDefault();

    const updatedCar = {
        brand: document.getElementById('update-brand').value,
        country: document.getElementById('update-country').value,
        year: document.getElementById('update-year').value,
        engineVolume: document.getElementById('update-engineVolume').value,
        price: document.getElementById('update-price').value,
    };

    const carId = document.getElementById('update-id').value;

    axios.put(`http://localhost:8080/api/cars/${carId}`, updatedCar)
        .then(response => {
            alert('Машина обновлена!');
            loadCars(); // Перезагружаем список машин
        })
        .catch(error => console.error('Ошибка при обновлении машины:', error));
});

// Функция для удаления машины
function deleteCar(id) {
    axios.delete(`http://localhost:8080/api/cars/${id}`)
        .then(response => {
            alert('Машина удалена!');
            loadCars(); // Перезагружаем список машин
        })
        .catch(error => console.error('Ошибка при удалении машины:', error));
}

// Функция для заполнения формы обновления машины
function fillUpdateForm(id) {
    axios.get(`http://localhost:8080/api/cars/${id}`)
        .then(response => {
            const car = response.data;
            document.getElementById('update-id').value = car.id;
            document.getElementById('update-brand').value = car.brand;
            document.getElementById('update-country').value = car.country;
            document.getElementById('update-year').value = car.year;
            document.getElementById('update-engineVolume').value = car.engineVolume;
            document.getElementById('update-price').value = car.price;
        })
        .catch(error => console.error('Ошибка при загрузке данных машины:', error));
}

// Загружаем автомобили при загрузке страницы
window.onload = loadCars;
