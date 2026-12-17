import com.hristo.spring_under_the_hood.CustomAnnotations.ClassAnnotation.MostImportantClass;
import com.hristo.spring_under_the_hood.CustomAnnotations.ClassAnnotation.NotImportantClass;
import com.hristo.spring_under_the_hood.CustomAnnotations.ClassAnnotation.VeryImportant;
import java.lang.annotation.Annotation;
void main() {

    MostImportantClass myImportantClass = new MostImportantClass("Important");
    NotImportantClass notImportantClass = new NotImportantClass("Not Important");

    if(myImportantClass.getClass().isAnnotationPresent(VeryImportant.class)){
        //System.out.println(Arrays.stream(myImportantClass.getClass().getDeclaredAnnotations()).toList());
        System.out.println(myImportantClass.getClass().getSimpleName() + " - Important");
        System.out.println("Annotation List: ");

        for(Annotation annotation: myImportantClass.getClass().getDeclaredAnnotations()){
            System.out.println(annotation.annotationType().getSimpleName());
        }
    }else{
        System.out.println("Not annotated with importance");
    }

    if(notImportantClass.getClass().isAnnotationPresent(VeryImportant.class)){
        System.out.println(notImportantClass.name);
    }else{
        System.out.println(notImportantClass.getClass().getSimpleName() + " - Not annotated with importance");
    }

}