import com.hristo.spring_under_the_hood.CustomAnnotations.MethodAnnotation.ClassExample;
import com.hristo.spring_under_the_hood.CustomAnnotations.MethodAnnotation.RunNow;

void main() throws Exception{

    ClassExample classExample = new ClassExample("MyName", "MyPassword1234");


    for(Method method: classExample.getClass().getDeclaredMethods()){
        if(method.isAnnotationPresent(RunNow.class)){
            System.out.println(method.invoke(classExample));
        }else{
            System.out.println(method.getName() + " - Not allowed");
        }
    }



}