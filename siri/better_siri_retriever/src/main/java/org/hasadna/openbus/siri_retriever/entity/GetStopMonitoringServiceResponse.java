package org.hasadna.openbus.siri_retriever.entity;

import javax.xml.bind.annotation.*;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "GetStopMonitoringServiceResponseStructure", namespace = "http://new.webservice.namespace")
@XmlRootElement
public class GetStopMonitoringServiceResponse {

    @XmlElement(name = "Answer")
    StopMonitoringAnswer answer;

    @XmlTransient
    private String xmlContent;

    public StopMonitoringAnswer getAnswer() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAnswer(StopMonitoringAnswer answer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getXmlContent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setXmlContent(String xmlContent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
