package recetas.data;

import jakarta.xml.bind.*;
import java.io.File;

public class XmlPersister {
    private static final String FILE_NAME = "data.xml";
    private static XmlPersister theInstance;
    private JAXBContext context;

    public static XmlPersister instance() {
        if (theInstance == null) theInstance = new XmlPersister();
        return theInstance;
    }

    private XmlPersister() {
        try {
            context = JAXBContext.newInstance(Data.class);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public void save(Data data) throws Exception {
        Marshaller m = context.createMarshaller();
        m.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, Boolean.TRUE);
        m.marshal(data, new File(FILE_NAME));
    }

    public Data load() throws Exception {
        File f = new File(FILE_NAME);
        if (!f.exists()) return new Data(); // Primera vez
        Unmarshaller um = context.createUnmarshaller();
        return (Data) um.unmarshal(f);
    }
}
