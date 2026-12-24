
data class VehicleService(
    var serviceId: Int,
    var ownerName: String,
    var vehicleNumber: String,
    var vehicleType: String,
    var serviceType: String,
    var serviceCharge: Double,
    var serviceStatus: String
)

fun main() {

    val services = mutableListOf<VehicleService>()

    while (true) {

        println("\n===== VEHICLE SERVICE MANAGEMENT SYSTEM =====")
        println("1. Create Vehicle Service")
        println("2. Read Vehicle Services")
        println("3. Update Vehicle Service")
        println("4. Delete Vehicle Service")
        println("5. Exit")


        print("Enter your choice: ")
        val choice = readln().toIntOrNull()

        when (choice) {

            // CREATE
            1 -> {
                print("Enter Service ID: ")
                val id = readln().toInt()

                print("Enter Owner Name: ")
                val owner = readln()

                print("Enter Vehicle Number: ")
                val number = readln()

                print("Enter Vehicle Type: ")
                val type = readln()

                print("Enter Service Type: ")
                val service = readln()

                print("Enter Service Charge: ")
                val charge = readln().toDouble()

                print("Enter Service Status: ")
                val status = readln()

                val newService = VehicleService(
                    id, owner, number, type,
                    service, charge, status
                )

                services.add(newService)

                println("Vehicle Service Added Successfully!")
            }

            // READ
            2 -> {
                if (services.isEmpty()) {
                    println("No Vehicle Services Found!")
                } else {
                    println("\n===== VEHICLE SERVICE DETAILS =====")

                    for (s in services) {
                        println("Service ID: ${s.serviceId}")
                        println("Owner Name: ${s.ownerName}")
                        println("Vehicle Number: ${s.vehicleNumber}")
                        println("Vehicle Type: ${s.vehicleType}")
                        println("Service Type: ${s.serviceType}")
                        println("Service Charge: ${s.serviceCharge}")
                        println("Service Status: ${s.serviceStatus}")
                        println("--------------------------------")
                    }
                }
            }

            // UPDATE
            3 -> {
                print("Enter Service ID to Update: ")
                val id = readln().toInt()

                val service = services.find {
                    it.serviceId == id
                }

                if (service != null) {

                    print("Enter New Owner Name: ")
                    service.ownerName = readln()

                    print("Enter New Vehicle Number: ")
                    service.vehicleNumber = readln()

                    print("Enter New Vehicle Type: ")
                    service.vehicleType = readln()

                    print("Enter New Service Type: ")
                    service.serviceType = readln()

                    print("Enter New Service Charge: ")
                    service.serviceCharge = readln().toDouble()

                    print("Enter New Service Status: ")
                    service.serviceStatus = readln()

                    println("Vehicle Service Updated Successfully!")

                } else {
                    println("Service ID Not Found!")
                }
            }

            // DELETE
            4 -> {
                print("Enter Service ID to Delete: ")
                val id = readln().toInt()

                val service = services.find {
                    it.serviceId == id
                }

                if (service != null) {
                    services.remove(service)
                    println("Vehicle Service Deleted Successfully!")
                } else {
                    println("Service ID Not Found!")
                }
            }

            // EXIT
            5 -> {
                println("Thank You!")
                return
            }

            else -> {
                println("Invalid Choice! Please Try Again.")
            }
        }
    }
}
