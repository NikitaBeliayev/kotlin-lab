package my.customers.data

import my.customers.domain.model.Client
import my.customers.domain.model.ClientType

interface ClientRepository {
    suspend fun getClients(): List<Client>
}

class InMemoryClientRepository : ClientRepository {

    private val clients = listOf(
        Client("101", "Анна", "BY-482910", "+375 29 111-22-33", ClientType.REGULAR),
        Client("102", "Дмитрий", "BY-573821", "+375 33 222-44-55", ClientType.MEDIUM),
        Client("103", "Мария", "BY-664732", "+375 44 333-66-77", ClientType.PREMIUM, "+375 17 900-11-22"),
        Client("104", "Игорь", "BY-755643", "+375 25 444-88-99", ClientType.REGULAR),
        Client("105", "Ольга", "BY-846554", "+375 29 555-00-11", ClientType.MEDIUM),
        Client("106", "Сергей", "BY-937465", "+375 33 666-22-44", ClientType.PREMIUM, "+375 17 900-33-44"),
        Client("107", "Екатерина", "BY-128376", "+375 44 777-55-66", ClientType.REGULAR),
        Client("108", "Артём", "BY-219287", "+375 25 888-77-88", ClientType.MEDIUM),
        Client("109", "Виктория", "BY-310198", "+375 29 999-11-00", ClientType.PREMIUM, "+375 17 900-55-66"),
        Client("110", "Никита", "BY-401009", "+375 33 101-20-30", ClientType.REGULAR),
        Client("111", "Алина", "BY-492110", "+375 44 202-30-40", ClientType.MEDIUM),
        Client("112", "Павел", "BY-583221", "+375 25 303-40-50", ClientType.PREMIUM, "+375 17 900-77-88"),
        Client("113", "Юлия", "BY-674332", "+375 29 404-50-60", ClientType.REGULAR),
        Client("114", "Максим", "BY-765443", "+375 33 505-60-70", ClientType.MEDIUM),
        Client("115", "Дарья", "BY-856554", "+375 44 606-70-80", ClientType.PREMIUM, "+375 17 900-99-00"),
        Client("116", "Кирилл", "BY-947665", "+375 25 707-80-90", ClientType.REGULAR),
        Client("117", "София", "BY-138776", "+375 29 808-90-01", ClientType.MEDIUM),
        Client("118", "Роман", "BY-229887", "+375 33 909-01-12", ClientType.PREMIUM, "+375 17 900-12-34"),
        Client("119", "Полина", "BY-320998", "+375 44 110-12-23", ClientType.REGULAR),
        Client("120", "Андрей", "BY-411009", "+375 25 221-23-34", ClientType.MEDIUM)
    )

    override suspend fun getClients(): List<Client> = clients
}
