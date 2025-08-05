package com.examly.springapp;

import java.io.File;
import org.springframework.http.MediaType;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(classes = SpringappApplication.class)
@AutoConfigureMockMvc
class SpringappApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    // Test adding an instructor through the controller
    @Test
    void test_Add_Instructor() throws Exception {
        String instructorJson = "{\"name\": \"Jane Doe\",\"teachingStyle\": \"Classic\",\"danceSpecialty\": \"Hatha Dance\",\"availability\": \"Weekends\",\"phoneNumber\": \"9876543210\"}";
        mockMvc.perform(MockMvcRequestBuilders.post("/addInstructor")
                .contentType(MediaType.APPLICATION_JSON)
                .content(instructorJson)
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andReturn();
    }

    // Test adding an instructor with missing teachingStyle (exception case)
    @Test
    void test_Add_Instructor_With_Missing_Teaching_Style() throws Exception {
        String instructorJson = "{\"name\": \"John Doe\",\"teachingStyle\": \"\",\"danceSpecialty\": \"Vinyasa Dance\",\"availability\": \"Weekends\",\"phoneNumber\": \"9876543211\"}";

        mockMvc.perform(MockMvcRequestBuilders.post("/addInstructor")
                .contentType(MediaType.APPLICATION_JSON)
                .content(instructorJson)
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest()) // Expecting a bad request for missing teachingStyle
                .andExpect(jsonPath("$").value("Teaching Style cannot be empty.")); // Adjust the message based on your exception handling
    }

    // Test fetching all instructors from the controller
    @Test
    void test_Get_AllInstructors() throws Exception {
        mockMvc.perform(get("/getAllInstructors")
                .accept(MediaType.APPLICATION_JSON))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andReturn();
    }

    // Verify the controller folder exists
    @Test
    public void test_Controller_Directory_Exists() {
        String directoryPath = "src/main/java/com/examly/springapp/controller";
        File directory = new File(directoryPath);
        assertTrue(directory.exists() && directory.isDirectory());
    }

    // Verify the InstructorController class exists
    @Test
    public void test_InstructorController_File_Exists() {
        String filePath = "src/main/java/com/examly/springapp/controller/InstructorController.java";
        File file = new File(filePath);
        assertTrue(file.exists() && file.isFile());
    }

    // Verify the model folder exists
    @Test
    public void test_Model_Directory_Exists() {
        String directoryPath = "src/main/java/com/examly/springapp/model";
        File directory = new File(directoryPath);
        assertTrue(directory.exists() && directory.isDirectory());
    }

    // Verify the Instructor model file exists
    @Test
    public void test_Instructor_File_Exists() {
        String filePath = "src/main/java/com/examly/springapp/model/Instructor.java";
        File file = new File(filePath);
        assertTrue(file.exists() && file.isFile());
    }

    // Verify the repository folder exists
    @Test
    public void test_Repository_Folder_Exists() {
        String directoryPath = "src/main/java/com/examly/springapp/repository";
        File directory = new File(directoryPath);
        assertTrue(directory.exists() && directory.isDirectory());
    }

    // Verify the service folder exists
    @Test
    public void test_Service_Folder_Exists() {
        String directoryPath = "src/main/java/com/examly/springapp/service";
        File directory = new File(directoryPath);
        assertTrue(directory.exists() && directory.isDirectory());
    }

    // Verify the InstructorService class exists
    @Test
    public void test_InstructorService_Class_Exists() {
        checkClassExists("com.examly.springapp.service.InstructorService");
    }

    // Verify the Instructor model class exists
    @Test
    public void test_InstructorModel_Class_Exists() {
        checkClassExists("com.examly.springapp.model.Instructor");
    }

    // Check that the Instructor model has a 'name' field
    @Test
    public void test_Instructor_Model_Has_name_Field() {
        checkFieldExists("com.examly.springapp.model.Instructor", "name");
    }

    // Check that the Instructor model has a 'teachingStyle' field
    @Test
    public void test_Instructor_Model_Has_teachingStyle_Field() {
        checkFieldExists("com.examly.springapp.model.Instructor", "teachingStyle");
    }

    // Check that the Instructor model has a 'danceSpecialty' field
    @Test
    public void test_Instructor_Model_Has_danceSpecialty_Field() {
        checkFieldExists("com.examly.springapp.model.Instructor", "danceSpecialty");
    }

    // Check that the Instructor model has a 'phoneNumber' field
    @Test
    public void test_Instructor_Model_Has_phoneNumber_Field() {
        checkFieldExists("com.examly.springapp.model.Instructor", "phoneNumber");
    }

    // Check that the InstructorRepo implements JpaRepository
    @Test
    public void test_InstructorRepo_Extends_JpaRepository() {
        checkClassImplementsInterface("com.examly.springapp.repository.InstructorRepo",
                "org.springframework.data.jpa.repository.JpaRepository");
    }

    // Verify that CORS configuration class exists
    @Test
    public void test_CorsConfiguration_Class_Exists() {
        checkClassExists("com.examly.springapp.configuration.CorsConfiguration");
    }

    // Verify that CORS configuration has the Configuration annotation
    @Test
    public void test_CorsConfiguration_Has_Configuration_Annotation() {
        checkClassHasAnnotation("com.examly.springapp.configuration.CorsConfiguration",
                "org.springframework.context.annotation.Configuration");
    }

    // Verify that InvalidTeaching StyleException class exists
    @Test
    public void test_InvalidTeachingStyleException_Class_Exists() {
        checkClassExists("com.examly.springapp.exception.InvalidTeachingStyleException");
    }

    // Verify that InvalidTeaching StyleException extends RuntimeException
    @Test
    public void test_InvalidTeachingStyleException_Extends_RuntimeException() {
        try {
            Class<?> clazz = Class.forName("com.examly.springapp.exception.InvalidTeachingStyleException");
            assertTrue(RuntimeException.class.isAssignableFrom(clazz),
                    "InvalidTeachingStyleException should extend RuntimeException");
        } catch (ClassNotFoundException e) {
            fail("InvalidTeachingStyleException class does not exist.");
        }
    }

    // Helper method to check if a class exists
    private void checkClassExists(String className) {
        try {
            Class.forName(className);
        } catch (ClassNotFoundException e) {
            fail("Class " + className + " does not exist.");
        }
    }

    // Helper method to check if a field exists in a class
    private void checkFieldExists(String className, String fieldName) {
        try {
            Class<?> clazz = Class.forName(className);
            clazz.getDeclaredField(fieldName);
        } catch (ClassNotFoundException | NoSuchFieldException e) {
            fail("Field " + fieldName + " in class " + className + " does not exist.");
        }
    }

    // Helper method to check if a class implements an interface
    private void checkClassImplementsInterface(String className, String interfaceName) {
        try {
            Class<?> clazz = Class.forName(className);
            Class<?> interfaceClazz = Class.forName(interfaceName);
            assertTrue(interfaceClazz.isAssignableFrom(clazz));
        } catch (ClassNotFoundException e) {
            fail("Class " + className + " or interface " + interfaceName + " does not exist.");
        }
    }

    // Helper method to check if a class has a specific annotation
    private void checkClassHasAnnotation(String className, String annotationName) {
        try {
            Class<?> clazz = Class.forName(className);
            Class<?> annotationClazz = Class.forName(annotationName);
            assertTrue(clazz.isAnnotationPresent((Class<? extends java.lang.annotation.Annotation>) annotationClazz));
        } catch (ClassNotFoundException e) {
            fail("Class " + className + " or annotation " + annotationName + " does not exist.");
        }
    }
}
