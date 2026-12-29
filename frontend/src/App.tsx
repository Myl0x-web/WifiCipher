const modules = [
  ["Network overview", "A clear view of your authorised network and its status."],
  ["Devices", "Review devices explicitly enrolled by the network owner."],
  ["Threat centre", "Review security events and alerts."],
  ["Diagnostics", "Run non-invasive checks and inspect results."],
  ["Password lab", "Generate strong passwords locally in your browser."],
  ["Access & permissions", "Review connected agents, scopes and approvals."]
];

export default function App() {
  return <main className="shell">
    <header><div className="brand"><span className="mark">W</span><div><strong>WifiCipher</strong><small>NETWORK SECURITY WORKSPACE</small></div></div><span className="status"><i/> Prototype</span></header>
    <section className="hero"><p className="eyebrow">SECURITY DASHBOARD</p><h1>Your network.<br/><em>Your control.</em></h1><p className="intro">A privacy-first workspace for understanding and improving networks you own or are authorised to manage.</p><div className="notice">Demo mode · No devices are being scanned or controlled.</div></section>
    <section className="grid">{modules.map(([name,desc],i)=><article key={name}><span className="number">0{i+1}</span><h2>{name}</h2><p>{desc}</p><span className="coming">FOUNDATION MODULE</span></article>)}</section>
    <footer>WifiCipher · Explicit consent · Least privilege · Auditability</footer>
  </main>;
}