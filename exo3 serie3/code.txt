//exo3 serie2
import scala.collection.mutable.ArrayBuffer
import scala.io.Source

val filename = "C:/spark/bbb.txt"
val fileContent = Source.fromFile(filename).getLines.mkString
println(fileContent.getClass)

var array = ArrayBuffer[String]()
var array5 = ArrayBuffer[String]()


for( i <-0 to fileContent.length()-4){
       var strr = fileContent.substring(i,i+4)
	if(strr == "CCCC" || strr == "GGGG")
        {
		array += strr	;
		array5 += strr +" "+ i.toString;
		
	}
	else {
		for( j <-0 to strr.length()-3){
			
			var strr1 = strr.substring(j,j+3)
			//println(strr , strr1 ,j)
			if(strr1 == "AAA" || strr1 == "TTT")
				{
					
					array += strr1;
					array5 += strr1 +" "+ (i+j).toString;
				}
		}
		
	}
}

for(k <- 0 to array5.length-1){
	if(array5(k) == array5(k+1)){
		//var str = array5(k).substring(4);
		//println(str);
		array5.remove(k);		
	}
}


for(k <- 0 to array.length-1){
	if(array(k) != "GGGG" && array(k) != "CCCC") {
	if(array(k) == array(k+1)){
		array.remove(k);		
	}
}
}
array
array5
         	   
val tab =array.toArray
val mapdata=tab.map(word => (word,1))
val rdd = sc.parallelize(mapdata , numSlices=1000)
val result = rdd.reduceByKey(_+_)	 
result.collect
for((key,value)<- result) printf("%s %d\n",key,value)


var array2 = result.collect
var array3 = ArrayBuffer[String]()
for((key,value)<- array2){
	var stri = (key +" "+value.toString)
	array3 += stri;	
}

// on va travailler sur array5 et array 3
// premier tableau
array5
//deuxieme tableau
array3

for( i <-0 to array5.length -1){
	var str = array5(i).substring(0,4)
	//println(str);
	for(j <-0 to array3.length -1){
		var str1 =array3(j).substring(0,4)
		//println(str1);
		if(str.trim() == str1.trim()) {
			//println("yes");
			
			var strFin = array5(i).trim()+" "+array3(j).substring(4).trim();
			println(strFin);
			//array3 += str+" "+str1.substring(4).trim();				
}	
}
}

