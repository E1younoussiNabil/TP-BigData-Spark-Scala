//exo1 serie2
import scala.collection.mutable.ArrayBuffer
import scala.io.Source

val filename = "C:/spark/NewColi.txt"
val fileContent = Source.fromFile(filename).getLines.mkString
println(fileContent)

var array = ArrayBuffer[String]()
for( i <-1 to fileContent.length()){
       var strr = fileContent.substring(i-1,i)
       array += strr;
       }
	   
val tab =array.toArray
val mapdata=tab.map(word => (word,1))
val rdd = sc.parallelize(mapdata,numSlices=10000)
val result = rdd.reduceByKey(_+_)	 
result.collect
for((key,value)<- result) printf("%s %d\n",key,value)
