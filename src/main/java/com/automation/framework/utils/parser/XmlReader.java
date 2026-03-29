package com.automation.framework.utils.parser;

import com.automation.framework.enums.CommonExceptionType;
import com.automation.framework.exceptions.CommonException;
import com.automation.framework.model.request.auth.User;
import org.w3c.dom.*;
import org.xml.sax.SAXException;

import javax.xml.parsers.*;
import java.io.IOException;
import java.io.InputStream;

/**
 * Utility class to read user data from Environment-Local.xml.
 */
public class XmlReader {

    /**
     * Retrieves user details for the specified user type from Environment-Local.xml.
     *
     * @param userType the type of user to fetch
     * @return a {@link User} object with username and password
     * @throws RuntimeException if XML cannot be read or user is not found
     */
    public static User getUser(String userType) {
        String filePath = "config/environment/Environment-Local.xml";

        try (InputStream is = XmlReader.class.getClassLoader().getResourceAsStream(filePath)) {
            if (is == null) {
                throw new RuntimeException(CommonExceptionType.XML_FILE_NOT_FOUND.get() + filePath);
            }

            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.parse(is);

            NodeList users = doc.getElementsByTagName("user");

            for (int i = 0; i < users.getLength(); i++) {
                Element user = (Element) users.item(i);

                String name = user.getElementsByTagName("name").item(0).getTextContent();

                if (name.equalsIgnoreCase(userType)) {
                    String username = user.getElementsByTagName("username").item(0).getTextContent();
                    String password = user.getElementsByTagName("password").item(0).getTextContent();

                    return new User(username, password);
                }
            }

        } catch (ParserConfigurationException e) {
            throw new CommonException(CommonExceptionType.XML_PARSER_CONFIGURATION_ISSUE_WHILE_READING.get() + filePath, e);

        } catch (SAXException e) {
            throw new CommonException(CommonExceptionType.INVALID_XML_FORMAT.get() + filePath, e);

        } catch (IOException e) {
            throw new CommonException(CommonExceptionType.IO_ERROR_WHILE_READING_XML.get() + filePath, e);
        }

        throw new CommonException(CommonExceptionType.USER_NOT_FOUND_IN_XML.get() + userType);
    }
}