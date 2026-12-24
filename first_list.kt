
fun main() {
val thelist=listOf("one","two","three","four")
println(thelist)
val themutablelist=mutableListOf("one","two","three","four")
println(themutablelist)
themutablelist.add("five")
println(themutablelist)
//method1
for (i in thelist.indices){
println(thelist[i])
}
//method2
val itr=thelist.listIterator()
while (itr.hasNext()){
println(itr.next())
}
thelist.forEach{println(it)}
}