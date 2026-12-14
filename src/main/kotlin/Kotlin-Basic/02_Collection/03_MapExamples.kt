package `Kotlin-Basic`.`02_Collection`

fun main(){
    val employees = mapOf(
        101 to "Ravi",
        102 to "Priya",
        103 to "John",
        104 to "Priya"
    )

    //Access the value using key
    println(employees[101])

    //Get all keys
    println(employees.values)

    //Iterate Map
    employees.forEach { (id, name)->
        println("ID: $id, Name: $name")
    }

    /*To check is specific key is already included in a map,
    use the .containsKey() function
    */
    // Check whether a specific key exists
    println(employees.containsKey(101))

    // Check whether a specific value exists
    println(employees.containsValue("John"))

    //Mutable Map
    val employeeData: MutableMap<Int, String> = mutableMapOf(
        101 to "Ravi",
        102 to "Priya",
    )

    //you can use the indexed access operator[] to add item to a mutable map
    employeeData[103] = "John"

    //To remove item from mutable map, use remove() function
    employeeData.remove(101)
    println(employeeData)

    //to count
    println("This map has ${employeeData.count()} key-value pairs")

}


/*Notes:
* Map stores key-value pairs.
* Keys must be unique.
* Values can be duplicated.
* To create a read only set 'Map', use the 'mapOf()' function.
* To create a mutable set 'MutableMap', use the 'mutableMapOf()' function.
*
Operation	                            Result
employees.count()	                    4
employees.values.distinct().count()	    3
employees.keys.count()	                4
employees.containsValue("Priya")	    true
 */

/*
- List – displaying API response items in RecyclerView or Compose LazyColumn.
- Map – storing key-value information.
- Set – avoiding duplicate values.
- filter() – filtering search results.
- map() – converting API models into UI models.*/