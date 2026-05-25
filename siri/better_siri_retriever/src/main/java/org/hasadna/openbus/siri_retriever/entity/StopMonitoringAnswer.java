package org.hasadna.openbus.siri_retriever.entity;

import uk.org.siri.siri.*;
import javax.xml.bind.annotation.*;
import java.util.List;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ProducerResponseEndpointStructure")
public class StopMonitoringAnswer extends AbstractServiceDeliveryStructure {

    @XmlElement(name = "ProducerRef", namespace = "http://www.siri.org.uk/siri")
    protected ParticipantRefStructure producerRef;

    @XmlElement(name = "ResponseMessageIdentifier", namespace = "http://www.siri.org.uk/siri")
    protected MessageQualifierStructure responseMessageIdentifier;

    @XmlElement(name = "RequestMessageRef", namespace = "http://www.siri.org.uk/siri")
    protected MessageRefStructure requestMessageRef;

    @XmlElement(name = "Status", namespace = "http://www.siri.org.uk/siri")
    Boolean status;

    @XmlElement(name = "StopMonitoringDelivery", namespace = "http://www.siri.org.uk/siri")
    List<StopMonitoringDeliveryStructure> stopMonitoringDelivery;

    public ParticipantRefStructure getProducerRef() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProducerRef(ParticipantRefStructure producerRef) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MessageQualifierStructure getResponseMessageIdentifier() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setResponseMessageIdentifier(MessageQualifierStructure responseMessageIdentifier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MessageRefStructure getRequestMessageRef() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRequestMessageRef(MessageRefStructure requestMessageRef) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boolean getStatus() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setStatus(Boolean status) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<StopMonitoringDeliveryStructure> getStopMonitoringDelivery() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setStopMonitoringDelivery(List<StopMonitoringDeliveryStructure> stopMonitoringDelivery) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
