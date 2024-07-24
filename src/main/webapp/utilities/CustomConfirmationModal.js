import { useState } from 'react';
import Button from 'react-bootstrap/Button';
import Modal from 'react-bootstrap/Modal';

function CustomDeleteModal({showModal, toggleModal, 
    modalHeaderText, modalBodyText, showModalSuccessButton, successButtonText, cancelButtonText, 
    showModalCancelButton, modalSuccessButtonCallBack, modalCancelButtonCallBack}) {

  return (
    <>
      <Modal
        show={showModal}
        onHide={() => toggleModal()}
        dialogClassName="modal-90w"
        aria-labelledby="custom-modal-styling-title"
      >
        <Modal.Header closeButton>
          <Modal.Title id="custom-modal-styling-title">
          {modalHeaderText}
          </Modal.Title>
        </Modal.Header>
        <Modal.Body>
          <p>
            {modalBodyText}
          </p>
          <div style={{display:"flex", justifyContent: "space-between", alignItems: "center"}}>
            {showModalCancelButton && <Button style={{backgroundColor: '#eee', color:'#000'}} id='cancelButton' onClick={() => modalCancelButtonCallBack()}>{cancelButtonText}</Button>}
            {showModalSuccessButton && <Button style={{backgroundColor: '#0B795F'}} id='successButton' onClick={() => modalSuccessButtonCallBack()}>{successButtonText}</Button>}
          </div>
        </Modal.Body>
      </Modal>
    </>
  );
}

export default CustomDeleteModal;