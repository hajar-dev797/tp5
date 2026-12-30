import builder.EmailPipelineBuilder;
import processor.Processor;

public class Main {
    public static void main(String[] args) {
        Processor pipeline = new EmailPipelineBuilder()
                .notEmpty()
                .trim()
                .toLowercase()
                .removeSpaces()
                .regex("^[a-z0-9._%+-]+@[a-z0-9.-]+\\.[a-z]{2,}$")
                .build();

        try {
            String result = pipeline.process("  TEST .email@ example.com ");
            System.out.println("Email valide : " + result);
        } catch (IllegalArgumentException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }
}
    //sans builder on fait :
    /**
     ProcessorPipeline pipeline = new ProcessorPipeline();
    pipeline.addProcessor(new NotEmptyValidator());
    pipeline.addProcessor(new TrimProcessor());
    pipeline.addProcessor(new LowercaseProcessor());

    String result = pipeline.process("  TEST@example.com ");
     **/

    // avec builder
    /** ona deja add dans chacun noEmpty trim...**/