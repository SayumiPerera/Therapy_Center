module lk.ijse.therapy_center {
    requires javafx.controls;
    requires javafx.fxml;
    //  requires javafx.web;

    requires net.sf.jasperreports.core;
    requires jakarta.persistence;
    requires java.sql;
    requires javafx.graphics;
    requires jbcrypt;
    requires static lombok;
    requires org.hibernate.orm.core;

    requires java.naming;
    requires java.desktop;
    requires java.mail;

//    requires org.controlsfx.controls;
//    requires com.dlsc.formsfx;
//    requires net.synedra.validatorfx;
//    requires org.kordamp.ikonli.javafx;
//    requires eu.hansolo.tilesfx;
    requires mysql.connector.j;
    requires java.persistence;
    opens lk.ijse.therapy_center.controller to javafx.fxml;


    opens lk.ijse.therapy_center.tm to javafx.base;

    // This allows Hibernate to see your Entity classes
    opens lk.ijse.therapy_center.entity to org.hibernate.orm.core;
    opens lk.ijse.therapy_center to javafx.fxml;
    exports lk.ijse.therapy_center;
}

//        opens lk.ijse.gdse.controller to javafx.fxml;
//        opens lk.ijse.gdse.dto.tm to javafx.base;
//        opens lk.ijse.gdse.config to jakarta.persistence;
//        opens lk.ijse.gdse.entity to org.hibernate.orm.core;
//
//        exports lk.ijse.gdse;
//        exports lk.ijse.gdse.controller;




//        opens com.serenity.entity to org.hibernate.orm.core;
//        opens com.serenity.view.tdm to javafx.base;
//        opens com.serenity.config to jakarta.persistence;
//
//        opens com.serenity.controller to javafx.fxml;
//
//
//        exports com.serenity;
//        exports com.serenity.view.tdm;
