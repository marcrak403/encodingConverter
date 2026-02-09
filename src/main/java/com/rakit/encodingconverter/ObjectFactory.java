
package com.rakit.encodingconverter;

import javax.xml.namespace.QName;
import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlElementDecl;
import jakarta.xml.bind.annotation.XmlRegistry;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the com.rakit.encodingconverter package. 
 * <p>An ObjectFactory allows you to programatically 
 * construct new instances of the Java representation 
 * for XML content. The Java representation of XML 
 * content can consist of schema derived interfaces 
 * and classes representing the binding of schema 
 * type definitions, element declarations and model 
 * groups.  Factory methods for each of these are 
 * provided in this class.
 * 
 */
@XmlRegistry
public class ObjectFactory {

    private final static QName _ConvertRequest_QNAME = new QName("http://rakit.com/encodingconverter", "convertRequest");
    private final static QName _ConvertResponse_QNAME = new QName("http://rakit.com/encodingconverter", "convertResponse");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.rakit.encodingconverter
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link FileType }
     * 
     */
    public FileType createFileType() {
        return new FileType();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link FileType }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link FileType }{@code >}
     */
    @XmlElementDecl(namespace = "http://rakit.com/encodingconverter", name = "convertRequest")
    public JAXBElement<FileType> createConvertRequest(FileType value) {
        return new JAXBElement<FileType>(_ConvertRequest_QNAME, FileType.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link FileType }{@code >}
     *
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link FileType }{@code >}
     */
    @XmlElementDecl(namespace = "http://rakit.com/encodingconverter", name = "convertResponse")
    public JAXBElement<FileType> createConvertResponse(FileType value) {
        return new JAXBElement<FileType>(_ConvertResponse_QNAME, FileType.class, null, value);
    }

}
