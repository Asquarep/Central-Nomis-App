import React from 'react'
import { Link} from 'react-router-dom'

const Footer = () => {
    const currentYear = new Date().getFullYear();
    return (
    <footer className="footer">
         <div className="footer-body">
        <div className="right-panel">
          © {currentYear} FMWA
          <span> Developed by </span>
          <Link to="/developer" aria-label="Link to developer's page">Data.Fi</Link>
        </div>
      </div>
    </footer>
    );
}

export default Footer
