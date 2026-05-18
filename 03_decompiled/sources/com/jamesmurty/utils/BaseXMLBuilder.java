package com.jamesmurty.utils;

import com.obs.services.internal.Constants;
import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.util.Map;
import java.util.Properties;
import javax.xml.namespace.NamespaceContext;
import javax.xml.namespace.QName;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.FactoryConfigurationError;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathConstants;
import javax.xml.xpath.XPathExpressionException;
import javax.xml.xpath.XPathFactory;
import net.iharder.Base64;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public abstract class BaseXMLBuilder {
    public static boolean failIfExternalEntityParsingCannotBeConfigured = true;
    private Document xmlDocument;
    private Node xmlNode;

    public BaseXMLBuilder(Document document) {
        this.xmlNode = null;
        this.xmlDocument = document;
        this.xmlNode = document.getDocumentElement();
    }

    public static Document createDocumentImpl(String str, String str2, boolean z, boolean z2) throws ParserConfigurationException, FactoryConfigurationError {
        DocumentBuilderFactory newInstance = DocumentBuilderFactory.newInstance();
        newInstance.setNamespaceAware(z2);
        enableOrDisableExternalEntityParsing(newInstance, z);
        Document newDocument = newInstance.newDocumentBuilder().newDocument();
        newDocument.appendChild((str2 == null || str2.length() <= 0) ? newDocument.createElement(str) : newDocument.createElementNS(str2, str));
        return newDocument;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x001c, code lost:
    
        r0 = new java.lang.String[]{"http://xml.org/sax/features/external-parameter-entities", "http://xerces.apache.org/xerces-j/features.html#external-parameter-entities", "http://xerces.apache.org/xerces2-j/features.html#external-parameter-entities"};
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void enableOrDisableExternalEntityParsing(javax.xml.parsers.DocumentBuilderFactory r5, boolean r6) {
        /*
            java.lang.String r0 = "http://xerces.apache.org/xerces-j/features.html#external-general-entities"
            java.lang.String r1 = "http://xerces.apache.org/xerces2-j/features.html#external-general-entities"
            java.lang.String r2 = "http://xml.org/sax/features/external-general-entities"
            java.lang.String[] r0 = new java.lang.String[]{r2, r0, r1}
            r1 = 0
            r2 = r1
        Lc:
            r3 = 3
            if (r2 >= r3) goto L18
            r4 = r0[r2]
            r5.setFeature(r4, r6)     // Catch: javax.xml.parsers.ParserConfigurationException -> L15
            goto L1c
        L15:
            int r2 = r2 + 1
            goto Lc
        L18:
            boolean r0 = com.jamesmurty.utils.BaseXMLBuilder.failIfExternalEntityParsingCannotBeConfigured
            if (r0 != 0) goto L52
        L1c:
            java.lang.String r0 = "http://xerces.apache.org/xerces-j/features.html#external-parameter-entities"
            java.lang.String r2 = "http://xerces.apache.org/xerces2-j/features.html#external-parameter-entities"
            java.lang.String r4 = "http://xml.org/sax/features/external-parameter-entities"
            java.lang.String[] r0 = new java.lang.String[]{r4, r0, r2}
        L26:
            if (r1 >= r3) goto L31
            r2 = r0[r1]
            r5.setFeature(r2, r6)     // Catch: javax.xml.parsers.ParserConfigurationException -> L2e
            goto L35
        L2e:
            int r1 = r1 + 1
            goto L26
        L31:
            boolean r5 = com.jamesmurty.utils.BaseXMLBuilder.failIfExternalEntityParsingCannotBeConfigured
            if (r5 != 0) goto L36
        L35:
            return
        L36:
            com.jamesmurty.utils.XMLBuilderRuntimeException r5 = new com.jamesmurty.utils.XMLBuilderRuntimeException
            javax.xml.parsers.ParserConfigurationException r0 = new javax.xml.parsers.ParserConfigurationException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Failed to set 'external-parameter-entities' feature to "
            r1.append(r2)
            r1.append(r6)
            java.lang.String r6 = r1.toString()
            r0.<init>(r6)
            r5.<init>(r0)
            throw r5
        L52:
            com.jamesmurty.utils.XMLBuilderRuntimeException r5 = new com.jamesmurty.utils.XMLBuilderRuntimeException
            javax.xml.parsers.ParserConfigurationException r0 = new javax.xml.parsers.ParserConfigurationException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Failed to set 'external-general-entities' feature to "
            r1.append(r2)
            r1.append(r6)
            java.lang.String r6 = r1.toString()
            r0.<init>(r6)
            r5.<init>(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.jamesmurty.utils.BaseXMLBuilder.enableOrDisableExternalEntityParsing(javax.xml.parsers.DocumentBuilderFactory, boolean):void");
    }

    public static Document parseDocumentImpl(InputSource inputSource, boolean z, boolean z2) throws ParserConfigurationException, SAXException, IOException {
        DocumentBuilderFactory newInstance = DocumentBuilderFactory.newInstance();
        newInstance.setNamespaceAware(z2);
        enableOrDisableExternalEntityParsing(newInstance, z);
        return newInstance.newDocumentBuilder().parse(inputSource);
    }

    public abstract BaseXMLBuilder a(String str, String str2);

    public String asString(Properties properties) throws TransformerException {
        StringWriter stringWriter = new StringWriter();
        toWriter(stringWriter, properties);
        return stringWriter.toString();
    }

    public void assertElementContainsNoOrWhitespaceOnlyTextNodes(Node node) {
        Node node2;
        NodeList childNodes = node.getChildNodes();
        int i = 0;
        while (true) {
            if (i >= childNodes.getLength()) {
                node2 = null;
                break;
            }
            if (3 == childNodes.item(i).getNodeType()) {
                node2 = childNodes.item(i);
                if (node2.getTextContent().replaceAll("\\s", "").length() > 0) {
                    break;
                }
            }
            i++;
        }
        if (node2 == null) {
            return;
        }
        throw new IllegalStateException("Cannot add sub-element to element <" + node.getNodeName() + "> that contains a Text node that isn't purely whitespace: " + node2);
    }

    public abstract BaseXMLBuilder attr(String str, String str2);

    public abstract BaseXMLBuilder attribute(String str, String str2);

    public void attributeImpl(String str, String str2) {
        Node node = this.xmlNode;
        if (node instanceof Element) {
            ((Element) node).setAttribute(str, str2);
            return;
        }
        throw new RuntimeException("Cannot add an attribute to non-Element underlying node: " + this.xmlNode);
    }

    public NamespaceContextImpl buildDocumentNamespaceContext() {
        return new NamespaceContextImpl(this.xmlDocument.getDocumentElement());
    }

    public abstract BaseXMLBuilder c(String str);

    public abstract BaseXMLBuilder cdata(String str);

    public abstract BaseXMLBuilder cdata(byte[] bArr);

    public void cdataImpl(String str) {
        this.xmlNode.appendChild(getDocument().createCDATASection(str));
    }

    public abstract BaseXMLBuilder cmnt(String str);

    public abstract BaseXMLBuilder comment(String str);

    public void commentImpl(String str) {
        this.xmlNode.appendChild(getDocument().createComment(str));
    }

    public abstract BaseXMLBuilder d(String str);

    public abstract BaseXMLBuilder d(byte[] bArr);

    public abstract BaseXMLBuilder data(String str);

    public abstract BaseXMLBuilder data(byte[] bArr);

    public abstract BaseXMLBuilder document();

    public abstract BaseXMLBuilder e(String str);

    public abstract BaseXMLBuilder elem(String str);

    public abstract BaseXMLBuilder element(String str);

    public abstract BaseXMLBuilder element(String str, String str2);

    public String elementAsString(Properties properties) throws TransformerException {
        StringWriter stringWriter = new StringWriter();
        toWriter(false, stringWriter, properties);
        return stringWriter.toString();
    }

    public abstract BaseXMLBuilder elementBefore(String str);

    public abstract BaseXMLBuilder elementBefore(String str, String str2);

    public Element elementBeforeImpl(String str) {
        return elementBeforeImpl(str, this.xmlNode.lookupNamespaceURI(getPrefixFromQualifiedName(str)));
    }

    public Element elementImpl(String str, String str2) {
        assertElementContainsNoOrWhitespaceOnlyTextNodes(this.xmlNode);
        return str2 == null ? getDocument().createElement(str) : getDocument().createElementNS(str2, str);
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof BaseXMLBuilder)) {
            return false;
        }
        BaseXMLBuilder baseXMLBuilder = (BaseXMLBuilder) obj;
        return this.xmlDocument.equals(baseXMLBuilder.getDocument()) && this.xmlNode.equals(baseXMLBuilder.getElement());
    }

    public Document getDocument() {
        return this.xmlDocument;
    }

    public Element getElement() {
        Node node = this.xmlNode;
        if (node instanceof Element) {
            return (Element) node;
        }
        return null;
    }

    public String getPrefixFromQualifiedName(String str) {
        int indexOf = str.indexOf(58);
        if (indexOf > 0) {
            return str.substring(0, indexOf);
        }
        return null;
    }

    public abstract BaseXMLBuilder i(String str, String str2);

    public abstract BaseXMLBuilder importXMLBuilder(BaseXMLBuilder baseXMLBuilder);

    public void importXMLBuilderImpl(BaseXMLBuilder baseXMLBuilder) {
        assertElementContainsNoOrWhitespaceOnlyTextNodes(this.xmlNode);
        this.xmlNode.appendChild(getDocument().importNode(baseXMLBuilder.getDocument().getDocumentElement(), true));
    }

    public abstract BaseXMLBuilder insertInstruction(String str, String str2);

    public void insertInstructionImpl(String str, String str2) {
        getDocument().insertBefore(getDocument().createProcessingInstruction(str, str2), this.xmlNode);
    }

    public abstract BaseXMLBuilder inst(String str, String str2);

    public abstract BaseXMLBuilder instruction(String str, String str2);

    public void instructionImpl(String str, String str2) {
        this.xmlNode.appendChild(getDocument().createProcessingInstruction(str, str2));
    }

    public String lookupNamespaceURIImpl(String str) {
        return this.xmlNode.lookupNamespaceURI(getPrefixFromQualifiedName(str));
    }

    public abstract BaseXMLBuilder namespace(String str);

    public abstract BaseXMLBuilder namespace(String str, String str2);

    public void namespaceImpl(String str, String str2) {
        if (!(this.xmlNode instanceof Element)) {
            throw new RuntimeException("Cannot add an attribute to non-Element underlying node: " + this.xmlNode);
        }
        if (str == null || str.length() <= 0) {
            ((Element) this.xmlNode).setAttributeNS("http://www.w3.org/2000/xmlns/", "xmlns", str2);
            return;
        }
        ((Element) this.xmlNode).setAttributeNS("http://www.w3.org/2000/xmlns/", "xmlns:" + str, str2);
    }

    public abstract BaseXMLBuilder ns(String str);

    public abstract BaseXMLBuilder ns(String str, String str2);

    public abstract BaseXMLBuilder r(String str);

    public abstract BaseXMLBuilder ref(String str);

    public abstract BaseXMLBuilder reference(String str);

    public void referenceImpl(String str) {
        this.xmlNode.appendChild(getDocument().createEntityReference(str));
    }

    public abstract BaseXMLBuilder root();

    public abstract BaseXMLBuilder stripWhitespaceOnlyTextNodes() throws XPathExpressionException;

    public void stripWhitespaceOnlyTextNodesImpl() throws XPathExpressionException {
        NodeList nodeList = (NodeList) XPathFactory.newInstance().newXPath().compile("//text()[normalize-space(.) = '']").evaluate(getDocument(), XPathConstants.NODESET);
        for (int i = 0; i < nodeList.getLength(); i++) {
            Node item = nodeList.item(i);
            item.getParentNode().removeChild(item);
        }
    }

    public abstract BaseXMLBuilder t(String str);

    public abstract BaseXMLBuilder text(String str);

    public abstract BaseXMLBuilder text(String str, boolean z);

    public void textImpl(String str, boolean z) {
        if (str == null) {
            throw new IllegalArgumentException("Illegal null text value");
        }
        if (z) {
            this.xmlNode.setTextContent(str);
        } else {
            this.xmlNode.appendChild(getDocument().createTextNode(str));
        }
    }

    public void toWriter(boolean z, Writer writer, Properties properties) throws TransformerException {
        StreamResult streamResult = new StreamResult(writer);
        DOMSource dOMSource = z ? new DOMSource(getDocument()) : new DOMSource(getElement());
        Transformer newTransformer = TransformerFactory.newInstance().newTransformer();
        if (properties != null) {
            for (Map.Entry entry : properties.entrySet()) {
                newTransformer.setOutputProperty((String) entry.getKey(), (String) entry.getValue());
            }
        }
        newTransformer.transform(dOMSource, streamResult);
    }

    public abstract BaseXMLBuilder up();

    public abstract BaseXMLBuilder up(int i);

    public Node upImpl(int i) {
        Node node = this.xmlNode;
        for (int i2 = 0; node.getParentNode() != null && i2 < i; i2++) {
            node = node.getParentNode();
        }
        return node;
    }

    public abstract BaseXMLBuilder xpathFind(String str) throws XPathExpressionException;

    public abstract BaseXMLBuilder xpathFind(String str, NamespaceContext namespaceContext) throws XPathExpressionException;

    public Node xpathFindImpl(String str, NamespaceContext namespaceContext) throws XPathExpressionException {
        Node node = (Node) xpathQuery(str, XPathConstants.NODE, namespaceContext);
        if (node != null && node.getNodeType() == 1) {
            return node;
        }
        throw new XPathExpressionException("XPath expression \"" + str + "\" does not resolve to an Element in context " + this.xmlNode + ": " + node);
    }

    public Object xpathQuery(String str, QName qName, NamespaceContext namespaceContext) throws XPathExpressionException {
        XPath newXPath = XPathFactory.newInstance().newXPath();
        if (namespaceContext != null) {
            newXPath.setNamespaceContext(namespaceContext);
        }
        try {
            return newXPath.compile(str).evaluate(this.xmlNode, qName);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public String asString() throws TransformerException {
        Properties properties = new Properties();
        properties.put("omit-xml-declaration", Constants.YES);
        return asString(properties);
    }

    public void cdataImpl(byte[] bArr) {
        this.xmlNode.appendChild(getDocument().createCDATASection(Base64.encodeBytes(bArr)));
    }

    public String elementAsString() throws TransformerException {
        Properties properties = new Properties();
        properties.put("omit-xml-declaration", Constants.YES);
        return elementAsString(properties);
    }

    public Element elementBeforeImpl(String str, String str2) {
        Element createElementNS;
        Node parentNode = this.xmlNode.getParentNode();
        assertElementContainsNoOrWhitespaceOnlyTextNodes(parentNode);
        if (str2 == null) {
            createElementNS = getDocument().createElement(str);
        } else {
            createElementNS = getDocument().createElementNS(str2, str);
        }
        parentNode.insertBefore(createElementNS, this.xmlNode);
        return createElementNS;
    }

    public BaseXMLBuilder(Node node, Node node2) {
        this.xmlDocument = null;
        this.xmlNode = node;
        if (node instanceof Document) {
            this.xmlDocument = (Document) node;
        } else {
            this.xmlDocument = node.getOwnerDocument();
        }
        if (node2 != null) {
            node2.appendChild(node);
        }
    }

    public void namespaceImpl(String str) {
        namespaceImpl(null, str);
    }

    public Object xpathQuery(String str, QName qName) throws XPathExpressionException {
        return xpathQuery(str, qName, null);
    }

    public void toWriter(Writer writer, Properties properties) throws TransformerException {
        toWriter(true, writer, properties);
    }
}
