import scala.collection.mutable.ArrayBuffer
import scala.io.Source
val filename = "C:/spark/testPalindrome.txt"
val fileContent = Source.fromFile(filename).getLines.mkString
println(fileContent)
val table = fileContent.split(" ") ;
table.length
val buf = collection.mutable.ArrayBuffer(table: _*)
for(i <- 1 to buf.length){
           var strInverse="" ;
         val palindrome= buf(i).trim();
           for(m <-palindrome.length()-1 to 0 by -1) {
                  strInverse = strInverse+palindrome.charAt(m);}
            if(strInverse.toLowerCase() != palindrome.toLowerCase()|| palindrome.toLowerCase().length() < 2 ){
           buf.remove(i)}
           }

val mapdata=tabll.map(word => (word,1))
val rdd = sc.parallelize(mapdata)
val result = rdd.reduceByKey(_+_)
result.collect
for((key,value)<- result) printf("%s %d\n",key,value)
