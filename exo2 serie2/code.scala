//exo2 serie2
import scala.collection.mutable.ArrayBuffer
import scala.io.Source

val filename = "C:/spark/test1.txt"
val fileContent = Source.fromFile(filename).getLines.mkString
println(fileContent.getClass)

var array = ArrayBuffer[String]()


for( i <-0 to fileContent.length()-3){
       var strr = fileContent.substring(i,i+3)
        
       array += strr  ;
       }

var iterator = 0;

var array4 = ArrayBuffer[String]()

for( i <-0 to fileContent.length()-3){
       var strr = fileContent.substring(i,i+3)
       array4 += strr + " " +iterator.toString() ;
	iterator = iterator + 1;
       }

	   
val tab =array.toArray
val mapdata=tab.map(word => (word,1))
val rdd = sc.parallelize(mapdata /*, numSlices=10000*/)
val result = rdd.reduceByKey(_+_)	 
result.collect
for((key,value)<- result) printf("%s %d\n",key,value)
var array2 = result.collect
var array3 = ArrayBuffer[String]()
for((key,value)<- array2){
	var stri = (key +" "+value.toString)
	array3 += stri;	
}
//tableau a aider pour le map reduce
array

//tableau avec nombre de chaque triplets
array3

//tableau avec position de chaque triplets
array4


for( i <-0 to array4.length -1){
	var str = array4(i).substring(0,3)
	//println(str);
	for(j <-0 to array3.length -1){
		var str1 =array3(j).substring(0,3)
		//println(str1);
		if(str.trim() == str1.trim()) {
			//println("yes");
			
			var strFin = array4(i).trim()+" "+array3(j).substring(4).trim();
			println(strFin);
			//array5 += str+" "+str1.substring(4).trim();				
}	
}
}

