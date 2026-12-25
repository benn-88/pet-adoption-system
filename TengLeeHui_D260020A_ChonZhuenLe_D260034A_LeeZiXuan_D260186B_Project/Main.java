import java.io.File;
import java.util.Optional;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Main extends Application {

    //connect AdoptiotionFile save adop record
    private AdoptionManager manager = new AdoptionManager();

    // add 3 tab 
    private BorderPane root = new BorderPane();
    private VBox homePage, recordPage, formPage;

    //tab 2  control 
    Label catCountLabel = new Label(); //show how many record(cat)   
    Label dogCountLabel = new Label(); //show record(dog) 
    Label totalLabel = new Label();    //total record (cat + dog) 
    TextField searchField = new TextField(); //search engine column           
    ListView<AdoptionRecord> recordList = new ListView<>(); //record list from form 

    //tab 3(form),control
    Label formTitle = new Label(); //title of form      
    TextField nameField = new TextField(); //fill the name      
    ComboBox<Pet> petBox = new ComboBox<>(); //drop-down     
    TextField phoneField = new TextField(); //fill phone num  
    Button saveButton = new Button("Add"); //button, when form new = add, edit form = save 
    Label feedbackLabel = new Label();  //show successfull or error 

    //which pet choose (cat /dog)
    private String currentType = "Cat";
    //no edit = new record
    private AdoptionRecord editingRecord = null;


    public void start(Stage stage) {
    	homePage = createHomeTab();
        recordPage = createRecordTab();
        formPage = createFormTab();

        refreshRecords();
        openForm("Cat", null);
        root.setCenter(homePage);

        stage.setScene(new Scene(root, 1000, 620));
        stage.setTitle("Pet Adoption System");
        stage.show();
    }

    // Home page,create cat and dog image, summary button 
    VBox createHomeTab() {
        //big title of center 
        Label title = new Label("Pet Adoption System");
        title.setStyle("-fx-font-size: 35px; -fx-font-weight: bold;");

        // small title bottom big title
        Label subtitle = new Label("Pls choose the pet you want to adopt");
        subtitle.setStyle("-fx-font-size: 20px ");

        //left right put cat / dog png 
        HBox cards = new HBox(100, createPetCard("Cat", "cat.png"), createPetCard("Dog", "dog.png"));
        cards.setAlignment(Pos.CENTER); // center 

        //button of summary .press will to summary page
        Button summaryButton = new Button("Summary");
        summaryButton.setOnAction(e -> {
            refreshRecords();  //refresh data first       
            root.setCenter(recordPage); // change to summary page  
        });

        //arrange everything from top to bottom place at center 
        VBox box = new VBox(25, title, subtitle, cards, summaryButton);
        box.setAlignment(Pos.CENTER);
        box.setPadding(new Insets(30));
        return box; //return the box when requested 
    }

        //create image & button for cat dog , image file
      VBox createPetCard(String type, String imageFile) {
        // set image size 
        ImageView imageView = new ImageView();
        imageView.setFitWidth(300);
        imageView.setFitHeight(300);
 
        //reads image from image file, if not found will not crash 
        File file = new File("images/" + imageFile);
        Image image = new Image(file.toURI().toString());
        
        if (image.isError()) {	
            System.out.println("Cannot load image: " + imageFile);
        } 
        	
        else {
            imageView.setImage(image);
        }

        // button press change to form page 
        Button button = new Button(type);
        button.setPrefWidth(120);
        button.setOnAction(e -> openForm(type, null));
        
        //image at top, button bottom image 
        VBox card = new VBox(12, imageView, button);
        card.setAlignment(Pos.CENTER);
        return card;
    }

    // Summary and Records
      VBox createRecordTab() {
        // summary area
        Label summaryTitle = new Label("Summary");
        summaryTitle.setStyle("-fx-font-size: 25px; -fx-font-weight: bold;");
        VBox summaryBox = new VBox(7, catCountLabel, dogCountLabel, totalLabel);
        summaryBox.setPadding(new Insets(10));
        summaryBox.setStyle("-fx-border-color: black;");   

        //record title and dua add button 
        Label recordTitle = new Label("Record");
        recordTitle.setStyle("-fx-font-size: 25px; -fx-font-weight: bold;");
        Button addCat = new Button("Add: Cat");
        Button addDog = new Button("Add: Dog");
        //add = new form , edit = change info form 
        addCat.setOnAction(e -> openForm("Cat", null));   // open cat form
        addDog.setOnAction(e -> openForm("Dog", null));   // open dog form 
        HBox recordHeader = new HBox(10, recordTitle, addCat, addDog);

        //automatic research and update list whenever text changes
        searchField.setPromptText("Search name (adopter or pet)");
        //text of search engine,when start event do refreash record 
        searchField.textProperty().addListener((obs, oldValue, newValue) -> refreshRecords());

        //set every record have text + edit + remove button 
        recordList.setCellFactory(lv -> new ListCell<AdoptionRecord>() {
            protected void updateItem(AdoptionRecord record, boolean empty) {
                super.updateItem(record, empty);
               //no need show null record place 
                if (empty || record == null) {
                    setText(null);
                    setGraphic(null);
                    return;
                }
                
                // show index .full name and animal name 
                Label text = new Label((getIndex() + 1) + ". " + record.toString());
                // let button stay right side ,so need spacing place 
                Region spacer = new Region();
                HBox.setHgrow(spacer, Priority.ALWAYS);
                
                //show edit and remove button 
                Button editButton = new Button("Edit");
                Button removeButton = new Button("Remove");
                // button edit open form edit 
                editButton.setOnAction(e -> openForm(record.getPet().getType(), record));
                // button remove to delete record 
                removeButton.setOnAction(e -> handleRemove(record));

                // array text, spacing ,edit button and romove 
                HBox row = new HBox(10, text, spacer, editButton, removeButton);
                row.setAlignment(Pos.CENTER_LEFT);
                setText(null);
                setGraphic(row);
            }
        });

        // array page summary 
        VBox box = new VBox(12, summaryTitle, summaryBox, recordHeader, searchField, recordList);
        box.setPadding(new Insets(20));
        Button homeButton = new Button("Home");
        homeButton.setOnAction(e -> root.setCenter(homePage)); // back to home page 
        box.getChildren().add(0, homeButton);
        return box;
    }

    // update record = change summary number (do refresh)
    private void refreshRecords() {
        // take search textfield words , if null show all record 
        String keyword = searchField.getText() == null ? "" : searchField.getText().trim();
        // go to adoptionManage fill sutable word 
        recordList.setItems(FXCollections.observableArrayList(manager.search(keyword))); //record put in listView 
        recordList.refresh();
        
        // update summary num 
        catCountLabel.setText("Cat Records : " + manager.countByType("Cat"));
        dogCountLabel.setText("Dog Records : " + manager.countByType("Dog"));
        totalLabel.setText("Total Records : " + manager.getTotalRecords());
    }

    // event remove , show the comfirm window , comfirm = delete  
    private void handleRemove(AdoptionRecord record) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION, " Remove this record?\n" + record.toString(), ButtonType.OK, ButtonType.CANCEL);
        alert.setHeaderText(null);
        alert.setGraphic(null);
        
        // show ok and cancel button 
        Optional<ButtonType> result = alert.showAndWait(); //wait to comfirm 
        if (result.isPresent() && result.get() == ButtonType.OK) {
            manager.removeRecord(record);   // when remove record ,pet become False = can adoption 
            if (record == editingRecord) {
                openForm(currentType, null);
                root.setCenter(recordPage);
            }
            refreshRecords();   //remove record summary num also be change   
        }
    }

    // Form 
    private VBox createFormTab() {
        formTitle.setStyle("-fx-font-size: 25px; -fx-font-weight: bold;");

        // let use know need to choose pet 
        petBox.setPromptText("Select a pet");
        petBox.setPrefWidth(300);

        // when press add / save button ,do handleSave record 
        saveButton.setPrefWidth(120);
        saveButton.setOnAction(e -> handleSave());

        // array title, full name ,pet , phone num, feedback(when error will show page)
        VBox box = new VBox(10, formTitle,
        new Label("Full Name"), nameField,
        new Label("Pet"), petBox,
        new Label("Phone Number"), phoneField, saveButton, feedbackLabel);
        box.setPadding(new Insets(30));
        Button homeButton = new Button("Home");
        homeButton.setOnAction(e -> root.setCenter(homePage));
        box.getChildren().add(0, homeButton);
        return box;
    }

    // terima type(dog /cat) and record 
    private void openForm(String type, AdoptionRecord record) {
        currentType = type;  //private String currentType = "Cat"; (top)
        editingRecord = record;  //editingRecord = record;
        
        // put this type of pet in the drop-down (cat / dog)
        petBox.setItems(FXCollections.observableArrayList(manager.getPetsByType(type)));
        feedbackLabel.setText("");   // clear old message
        
        if (record == null) {
            //handle function 1 -when openform not have record = Add = new record 
            formTitle.setText("Adoption Form - " + type);
            nameField.clear();
            phoneField.clear();
            petBox.setValue(null);
            saveButton.setText("Add");
        } 
        
        else {
            // handle function 2 -when editrecord = record = edit form  
            formTitle.setText("Edit Record - " + type);
            nameField.setText(record.getAdopter().getFullName());
            phoneField.setText(record.getAdopter().getPhone());
            petBox.setValue(record.getPet());
            saveButton.setText("Save");
        }
       
        root.setCenter(formPage);
    }

    //after press add /save ,check input first , after new record /edit record  
    private void handleSave() {
        // imput from use
        String name = nameField.getText().trim();
        String phone = phoneField.getText().trim();
        Pet pet = petBox.getValue();

        // Validation
        // 1. name must be enter 
          if (name.isEmpty()) {
            showFeedback("Please enter your full name.", false);
            return;
        }
        
        // 2. must choose pet 
        if (pet == null) {
            showFeedback("Please select a pet.", false);
            return;
        }
        
        // 3. phone can not be null, have num = can save 
        if (phone.isEmpty()) {
            showFeedback("Please enter your phone number.", false);
            return;
        }

        // exception handling  
        // if pet adopted, manage will throw error and show feedback, system not crash
        try {
            if (editingRecord == null) { //null = new record 
                Adopter adopter = new Adopter(name, phone);
                manager.addRecord(new AdoptionRecord(adopter, pet));
            }
            
            else { //!null = edit record ,remind manage: find old data and edit 
                manager.updateRecord(editingRecord, name, phone, pet);
            }
            
            refreshRecords();             // refresh record & summary
            openForm(currentType, null);  // open new empty form 
            showFeedback("Saved successfully.", true); //show successfu msg 
            root.setCenter(recordPage);   // show record page 
        }
        
        catch (IllegalArgumentException er) {
            // accept error msg -Soda has been adopted."
            showFeedback(er.getMessage(), false);
        }
    }

    //feedback msg when correct / wrong input 
    private void showFeedback(String message, boolean success) {
        feedbackLabel.setText(message);
        feedbackLabel.setStyle(success ? "-fx-text-fill: green;" : "-fx-text-fill: red;");
    }

    public static void main(String[] args) {
        launch(args);
    }
}